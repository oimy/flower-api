package soia.flower.domain.service.build

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.airflow.AirflowService
import soia.flower.domain.service.build.values.BuildJob

@Service
class BuildServiceImpl(
    private val buildJobService: BuildJobService,
    private val airflowService: AirflowService,
) :
    BuildService {

    companion object {
        private const val DAG_ID = "build_application_v1"
    }

    @Transactional
    override fun create(applicationSrl: Long, imageTag: String): BuildJob {
        val buildJob = buildJobService.save(applicationSrl, imageTag)
        airflowService.triggerDag(dagId = DAG_ID, conf = emptyMap())
        return buildJob
    }

}