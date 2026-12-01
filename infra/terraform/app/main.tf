# Everything needed to run Crumbs and Chaos on Cloud Run:
#   APIs -> Artifact Registry -> container image (built by Cloud Build) -> Cloud Run service,
#   plus a service account, the DB password in Secret Manager and the permissions between them.
#
# The Cloud SQL instance itself lives in ../crumbsdb; this folder only reads it.

locals {
  apis = [
    "run.googleapis.com",              # Cloud Run
    "cloudbuild.googleapis.com",       # builds the container image
    "artifactregistry.googleapis.com", # stores the container image
    "secretmanager.googleapis.com",    # keeps the DB password
    "sqladmin.googleapis.com",         # Cloud SQL connector
  ]

  # The repository root (three folders up from here), i.e. where the Dockerfile is.
  source_dir = abspath("${path.module}/../../..")

  # A fingerprint of the app's source. When any of these files change, Terraform
  # builds a new image and deploys it; otherwise it leaves the service alone.
  source_files = concat(
    ["pom.xml", "Dockerfile"],
    tolist(fileset(local.source_dir, "src/main/**")),
  )
  source_hash = sha1(join("", [for f in local.source_files : filesha1("${local.source_dir}/${f}")]))
  image_tag   = var.image_tag != "" ? var.image_tag : substr(local.source_hash, 0, 12)

  image = "${var.region}-docker.pkg.dev/${var.project_id}/${google_artifact_registry_repository.images.repository_id}/${var.service_name}:${local.image_tag}"
}

resource "google_project_service" "apis" {
  for_each           = toset(local.apis)
  service            = each.value
  disable_on_destroy = false
}

data "google_project" "this" {}

data "google_sql_database_instance" "crumbs" {
  name = var.instance_name
}

# --- Identity the app runs as -------------------------------------------------
resource "google_service_account" "app" {
  account_id   = "crumbs-app"
  display_name = "Crumbs and Chaos (Cloud Run)"
}

# Allows the app to open connections to Cloud SQL.
resource "google_project_iam_member" "app_cloudsql_client" {
  project = var.project_id
  role    = "roles/cloudsql.client"
  member  = "serviceAccount:${google_service_account.app.email}"
}

# --- Database password in Secret Manager -----------------------------------------
resource "google_secret_manager_secret" "db_password" {
  secret_id = "crumbs-db-password"
  replication {
    auto {}
  }
  depends_on = [google_project_service.apis]
}

resource "google_secret_manager_secret_version" "db_password" {
  secret      = google_secret_manager_secret.db_password.id
  secret_data = var.db_password
}

resource "google_secret_manager_secret_iam_member" "app_reads_password" {
  secret_id = google_secret_manager_secret.db_password.id
  role      = "roles/secretmanager.secretAccessor"
  member    = "serviceAccount:${google_service_account.app.email}"
}

# --- Container image ----------------------------------------------------------------
resource "google_artifact_registry_repository" "images" {
  location      = var.region
  repository_id = "crumbs"
  format        = "DOCKER"
  description   = "Container images for Crumbs and Chaos"

  # Keep the 5 newest images and delete older ones, so storage stays (nearly) free.
  cleanup_policies {
    id     = "keep-5-newest"
    action = "KEEP"
    most_recent_versions {
      keep_count = 5
    }
  }
  cleanup_policies {
    id     = "delete-old"
    action = "DELETE"
    condition {
      older_than = "604800s" # 7 days
    }
  }

  depends_on = [google_project_service.apis]
}

# Cloud Build runs as the Compute Engine default service account in new projects.
# Give it what it needs to build and push the image.
resource "google_project_iam_member" "builder" {
  project    = var.project_id
  role       = "roles/cloudbuild.builds.builder"
  member     = "serviceAccount:${data.google_project.this.number}-compute@developer.gserviceaccount.com"
  depends_on = [google_project_service.apis]
}

# Builds the image with Cloud Build ("gcloud builds submit") whenever the source changes.
# Terraform has no built-in way to build images, so this runs the gcloud command for you.
resource "terraform_data" "image" {
  input            = local.image # passed on as this resource's output, used by Cloud Run below
  triggers_replace = [local.image]

  provisioner "local-exec" {
    working_dir = local.source_dir
    command     = "gcloud builds submit --project '${var.project_id}' --tag '${local.image}' --quiet ."
  }

  depends_on = [
    google_artifact_registry_repository.images,
    google_project_iam_member.builder,
  ]
}

# --- The Cloud Run service -----------------------------------------------------------
resource "google_cloud_run_v2_service" "app" {
  name                = var.service_name
  location            = var.region
  ingress             = "INGRESS_TRAFFIC_ALL"
  deletion_protection = false # lets "terraform destroy" remove it

  template {
    service_account = google_service_account.app.email

    scaling {
      min_instance_count = 0 # scale to zero when nobody uses it: no cost while idle
      max_instance_count = var.max_instances
    }

    containers {
      image = terraform_data.image.output

      ports {
        container_port = 8080
      }

      resources {
        limits = {
          cpu    = "1"
          memory = "1Gi"
        }
        cpu_idle          = true # only billed while handling requests
        startup_cpu_boost = true # faster cold starts for Java
      }

      env {
        name  = "SPRING_PROFILES_ACTIVE"
        value = "cloudsql"
      }
      env {
        name  = "INSTANCE_CONNECTION_NAME"
        value = data.google_sql_database_instance.crumbs.connection_name
      }
      env {
        name  = "DB_NAME"
        value = var.database_name
      }
      env {
        name  = "DB_USER"
        value = var.db_user
      }
      env {
        name = "DB_PASSWORD"
        value_source {
          secret_key_ref {
            secret  = google_secret_manager_secret.db_password.secret_id
            version = google_secret_manager_secret_version.db_password.version
          }
        }
      }
      env {
        name  = "APP_REGISTRATION_ENABLED"
        value = tostring(var.registration_enabled)
      }

      # Cloud Run only sends traffic once the home page answers.
      startup_probe {
        http_get {
          path = "/"
        }
        initial_delay_seconds = 5
        period_seconds        = 5
        timeout_seconds       = 3
        failure_threshold     = 30
      }
    }
  }

  depends_on = [
    google_project_service.apis,
    google_project_iam_member.app_cloudsql_client,
    google_secret_manager_secret_iam_member.app_reads_password,
  ]
}

# Let anyone on the internet open the app (the app has its own login).
resource "google_cloud_run_v2_service_iam_member" "public" {
  count    = var.public ? 1 : 0
  name     = google_cloud_run_v2_service.app.name
  location = google_cloud_run_v2_service.app.location
  role     = "roles/run.invoker"
  member   = "allUsers"
}
