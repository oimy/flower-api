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

    @Transactional
    override fun create(
        buildJobSrl: Long,
        applicationSrl: Long,
        roleId: String,
        secretId: String,
    ) {
        deployJobService.save(buildJobSrl, applicationSrl, roleId, secretId)
        airflowService.triggerDag(dagId = "deploy", conf = emptyMap())
    }

}