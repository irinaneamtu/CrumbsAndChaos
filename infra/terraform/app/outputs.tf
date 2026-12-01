output "service_account_email" {
  description = "Cloud Run runs the app as this account."
  value       = google_service_account.app.email
}

output "instance_connection_name" {
  value = data.google_sql_database_instance.crumbs.connection_name
}

output "db_password_secret" {
  value = google_secret_manager_secret.db_password.secret_id
}

output "region" {
  value = var.region
}

output "service_name" {
  value = var.service_name
}
