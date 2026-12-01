variable "project_id" {
  description = "Google Cloud project ID (the same one used for crumbsdb)."
  type        = string
}

variable "region" {
  description = "Region for Cloud Run and the image repository. Use the same region as the Cloud SQL instance."
  type        = string
  default     = "europe-west1"
}

variable "instance_name" {
  description = "Name of the existing Cloud SQL instance created by ../crumbsdb."
  type        = string
  default     = "crumbs-mysql"
}

variable "database_name" {
  description = "Database inside the instance."
  type        = string
  default     = "crumbsDb"
}

variable "db_user" {
  description = "Database user the app logs in as."
  type        = string
  default     = "crumbs_app"
}

variable "db_password" {
  description = "Password of db_user. Pass it with: export TF_VAR_db_password=\"$(terraform -chdir=<crumbsdb folder> output -raw db_password)\""
  type        = string
  sensitive   = true
}

variable "service_name" {
  description = "Name of the Cloud Run service."
  type        = string
  default     = "crumbs-and-chaos"
}

variable "public" {
  description = "Allow anyone on the internet to open the app (it still asks for a login). Set false if your organisation forbids public services."
  type        = bool
  default     = true
}

variable "registration_enabled" {
  description = "Allow new people to create an account. Set false once your family has accounts."
  type        = bool
  default     = true
}

variable "max_instances" {
  description = "Upper limit of app instances. Keeps costs and DB connections in check."
  type        = number
  default     = 2
}

variable "image_tag" {
  description = "Leave empty: the tag is computed from the source code, so a new image is built only when the code changes."
  type        = string
  default     = ""
}
