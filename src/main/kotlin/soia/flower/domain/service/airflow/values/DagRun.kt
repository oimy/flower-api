package soia.flower.domain.service.airflow.values

import soia.flower.infra.airflow.models.AirflowDagRunResponse
import java.time.OffsetDateTime

data class DagRun(
    val dagId: String,
    val dagRunId: String,
    val state: String,
    val queuedAt: OffsetDateTime?,
    val conf: Map<String, Any?>,
) {

    constructor(response: AirflowDagRunResponse) : this(
        dagId = response.dagId,
        dagRunId = response.dagRunId,
        state = response.state,
        queuedAt = response.queuedAt,
        conf = response.conf.orEmpty(),
    )

}
