output "instance_name" {
  value = google_sql_database_instance.crumbs.name
}

output "instance_connection_name" {
  description = "Use this with the Cloud SQL Auth Proxy: PROJECT:REGION:INSTANCE"
  value       = google_sql_database_instance.crumbs.connection_name
}

output "public_ip_address" {
  value = google_sql_database_instance.crumbs.public_ip_address
}

output "database_name" {
  value = google_sql_database.crumbs_db.name
}

output "db_user" {
  value = google_sql_user.app.name
}

output "db_password" {
  description = "Show with: terraform output -raw db_password"
  value       = local.db_password
  sensitive   = true
}
