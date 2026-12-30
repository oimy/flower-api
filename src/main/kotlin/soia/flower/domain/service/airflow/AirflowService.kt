package soia.flower.domain.service.airflow

import soia.flower.domain.service.airflow.values.DagRun

interface AirflowService {

    fun triggerDag(dagId: String, conf: Map<String, Any?> = emptyMap()): DagRun

}
