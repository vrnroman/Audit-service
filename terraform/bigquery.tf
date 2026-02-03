resource "google_bigquery_dataset" "audit_logs" {
  dataset_id  = var.audit_dataset_id
  description = "Audit Logs Dataset"
  location    = var.region
}

resource "google_bigquery_table" "events" {
  dataset_id = google_bigquery_dataset.audit_logs.dataset_id
  table_id   = "events"

  schema = <<EOF
[
  {
    "name": "eventId",
    "type": "STRING",
    "mode": "REQUIRED"
  },
  {
    "name": "timestamp",
    "type": "STRING",
    "mode": "REQUIRED"
  },
  {
    "name": "traceId",
    "type": "STRING",
    "mode": "NULLABLE"
  },
  {
    "name": "principal",
    "type": "STRING",
    "mode": "NULLABLE"
  },
  {
    "name": "serviceName",
    "type": "STRING",
    "mode": "NULLABLE"
  },
  {
    "name": "action",
    "type": "STRING",
    "mode": "NULLABLE"
  },
  {
    "name": "resourceType",
    "type": "STRING",
    "mode": "NULLABLE"
  },
  {
    "name": "resourceId",
    "type": "STRING",
    "mode": "NULLABLE"
  },
  {
    "name": "payload",
    "type": "RECORD",
    "mode": "NULLABLE",
    "fields": [
      {
        "name": "oldState",
        "type": "STRING",
        "mode": "NULLABLE"
      },
      {
        "name": "newState",
        "type": "STRING",
        "mode": "NULLABLE"
      }
    ]
  }
]
EOF
}
