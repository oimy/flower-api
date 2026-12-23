package soia.flower.infra.airflow.models

import java.time.OffsetDateTime

data class AirflowDagRunResponse(
    val dagId: String,
    val dagRunId: String,
    val state: String,
    val queuedAt: OffsetDateTime?,
    val conf: Map<String, Any?>?,
)
