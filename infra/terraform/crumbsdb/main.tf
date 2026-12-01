# Strong password generated only when var.db_password is left empty.
resource "random_password" "db_user" {
  length           = 24
  special          = true
  override_special = "_-!#%"
}

locals {
  db_password = var.db_password != "" ? var.db_password : random_password.db_user.result
}

resource "google_sql_database_instance" "crumbs" {
  name             = var.instance_name
  region           = var.region
  database_version = "MYSQL_8_4"

  # Terraform-level guard: terraform destroy fails while this is true.
  deletion_protection = var.deletion_protection

  settings {
    # MySQL 8.4 defaults to Enterprise Plus, which does not allow small tiers.
    # Enterprise edition keeps the cheap shared-core tiers available.
    edition           = "ENTERPRISE"
    tier              = var.tier
    availability_type = "ZONAL" # single zone, cheapest; use REGIONAL for HA
    disk_type         = "PD_SSD"
    disk_size         = var.disk_size_gb
    disk_autoresize   = true

    # Google-level guard: blocks deletion from the Console/gcloud too.
    deletion_protection_enabled = var.deletion_protection

    backup_configuration {
      enabled            = var.backups_enabled
      binary_log_enabled = false
      start_time         = "03:00"
    }

    ip_configuration {
      ipv4_enabled = true
      ssl_mode     = "ENCRYPTED_ONLY"

      dynamic "authorized_networks" {
        for_each = var.authorized_networks
        content {
          name  = "allowed-${replace(authorized_networks.value, "/", "-")}"
          value = authorized_networks.value
        }
      }
    }

    maintenance_window {
      day  = 7 # Sunday
      hour = 3
    }
  }
}

resource "google_sql_database" "crumbs_db" {
  name      = var.database_name
  instance  = google_sql_database_instance.crumbs.name
  charset   = "utf8mb4"
  collation = "utf8mb4_0900_ai_ci"
}

resource "google_sql_user" "app" {
  name     = var.db_user
  instance = google_sql_database_instance.crumbs.name
  host     = "%"
  password = local.db_password
}
