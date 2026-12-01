output "url" {
  description = "Open this in your browser."
  value       = google_cloud_run_v2_service.app.uri
}

output "image" {
  description = "The container image that is running."
  value       = terraform_data.image.output
}

output "service_account_email" {
  value = google_service_account.app.email
}

output "instance_connection_name" {
  value = data.google_sql_database_instance.crumbs.connection_name
}
