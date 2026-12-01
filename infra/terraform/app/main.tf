# Everything the Cloud Run app needs around it. The Cloud SQL instance itself
# lives in ../crumbsdb; this folder only reads it.

locals {
  apis = [
    "run.googleapis.com",              # Cloud Run
    "cloudbuild.googleapis.com",       # builds the container from source
    "artifactregistry.googleapis.com", # stores the container image
    "secretmanager.googleapis.com",    # keeps the DB password
    "sqladmin.googleapis.com",         # Cloud SQL connector
  ]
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

# --- Build permissions ------------------------------------------------------------
# "gcloud run deploy --source" builds the image with the Compute Engine default
# service account. New projects often don't give it enough rights, so grant them.
resource "google_project_iam_member" "builder" {
  project    = var.project_id
  role       = "roles/cloudbuild.builds.builder"
  member     = "serviceAccount:${data.google_project.this.number}-compute@developer.gserviceaccount.com"
  depends_on = [google_project_service.apis]
}
