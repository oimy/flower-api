package soia.flower.domain.service.deploy

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.airflow.AirflowService

@Service
class DeployServiceImpl(
    private val deployJobService: DeployJobService,
    private val airflowService: AirflowService,
) :
    DeployService {

    companion object {
        private const val DAG_ID = "deploy_application_v1"
    }

    @Transactional
    override fun create(
        buildJobSrl: Long,
        applicationSrl: Long,
        roleId: String,
        secretId: String,
    ) {
        deployJobService.save(buildJobSrl, applicationSrl, roleId, secretId)
        airflowService.triggerDag(dagId = DAG_ID, conf = emptyMap())
    }

}