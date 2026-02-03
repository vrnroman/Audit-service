resource "google_pubsub_subscription" "audit_bq_sub" {
  name  = "audit-events-bq-sub"
  topic = google_pubsub_topic.audit_topic.name

  bigquery_config {
    table            = "${google_bigquery_table.events.project}.${google_bigquery_table.events.dataset_id}.${google_bigquery_table.events.table_id}"
    use_topic_schema = true
    write_metadata   = true
  }

  depends_on = [google_project_iam_member.pubsub_bq_writer, google_project_iam_member.pubsub_bq_metadata_viewer]
}
