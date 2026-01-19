variable "project_id" {
  description = "The GCP Project ID"
  type        = string
}

variable "region" {
  description = "The GCP Region"
  type        = string
  default     = "us-central1"
}

variable "audit_dataset_id" {
  description = "BigQuery Dataset ID"
  type        = string
  default     = "audit_logs"
}
