package soia.flower.infra.airflow.models

import java.time.OffsetDateTime

/**
 * @property logicalDate required key in Airflow 3, so it is sent even when null (null means a manual run without a logical date)
 * @property conf parameters passed to the DAG run
 */
data class AirflowDagRunRequest(
    val logicalDate: OffsetDateTime?,
    val conf: Map<String, Any?>,
)
