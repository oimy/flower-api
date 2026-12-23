package soia.flower.domain.service.airflow

import org.springframework.stereotype.Service
import soia.flower.domain.service.airflow.values.DagRun
import soia.flower.infra.airflow.AirflowClient

@Service
class AirflowServiceImpl(
    private val airflowClient: AirflowClient,
) :
    AirflowService {

    override fun triggerDag(dagId: String, conf: Map<String, Any?>): DagRun {
        val token = airflowClient.login()

        return DagRun(airflowClient.triggerDag(dagId = dagId, conf = conf, token = token))
    }

}
