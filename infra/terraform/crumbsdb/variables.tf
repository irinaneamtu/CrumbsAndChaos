variable "project_id" {
  description = "Google Cloud project ID where the Cloud SQL instance will be created."
  type        = string
}

variable "region" {
  description = "Region for the Cloud SQL instance (e.g. europe-west1, us-central1)."
  type        = string
  default     = "europe-west1"
}

variable "instance_name" {
  description = "Name of the Cloud SQL instance. Must be unique in the project; a deleted name can't be reused for about a week."
  type        = string
  default     = "crumbs-mysql"
}

variable "tier" {
  description = "Machine tier. db-f1-micro is the cheapest shared-core option (no SLA). Use db-g1-small or db-custom-1-3840 for more capacity."
  type        = string
  default     = "db-f1-micro"
}

variable "disk_size_gb" {
  description = "Initial storage size in GB (minimum 10). Storage auto-grows if needed."
  type        = number
  default     = 10
}

variable "database_name" {
  description = "Name of the database to create inside the instance."
  type        = string
  default     = "crumbsDb"
}

variable "db_user" {
  description = "Application user created on the instance."
  type        = string
  default     = "crumbs_app"
}

variable "db_password" {
  description = "Optional password for db_user. Leave empty to have Terraform generate a strong random one."
  type        = string
  default     = ""
  sensitive   = true
}

variable "authorized_networks" {
  description = "Optional list of CIDR ranges allowed to connect directly over the public IP, e.g. [\"203.0.113.7/32\"]. Empty means only Cloud SQL Auth Proxy / gcloud sql connect."
  type        = list(string)
  default     = []
}

variable "backups_enabled" {
  description = "Enable automated daily backups (small extra storage cost)."
  type        = bool
  default     = true
}

variable "deletion_protection" {
  description = "Protects the instance from being deleted by Terraform AND in the Cloud Console. Set to false (and apply) before running terraform destroy."
  type        = bool
  default     = true
}
