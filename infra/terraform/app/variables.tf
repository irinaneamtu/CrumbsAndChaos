variable "project_id" {
  description = "Google Cloud project ID (the same one used for crumbsdb)."
  type        = string
}

variable "region" {
  description = "Region for Cloud Run. Use the same region as the Cloud SQL instance."
  type        = string
  default     = "europe-west1"
}

variable "instance_name" {
  description = "Name of the existing Cloud SQL instance created by ../crumbsdb."
  type        = string
  default     = "crumbs-mysql"
}

variable "db_password" {
  description = "Password of the crumbs_app database user. Get it with: terraform -chdir=../crumbsdb output -raw db_password"
  type        = string
  sensitive   = true
}

variable "service_name" {
  description = "Name of the Cloud Run service (used by deploy.sh too)."
  type        = string
  default     = "crumbs-and-chaos"
}
