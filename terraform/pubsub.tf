resource "google_pubsub_schema" "audit_schema" {
  name       = "audit-schema"
  type       = "AVRO"
  definition = file("${path.module}/schemas/audit_event.avsc")
}

resource "google_pubsub_topic" "audit_topic" {
  name = "audit-events"

  schema_settings {
    schema   = google_pubsub_schema.audit_schema.id
    encoding = "JSON"
  }
}
