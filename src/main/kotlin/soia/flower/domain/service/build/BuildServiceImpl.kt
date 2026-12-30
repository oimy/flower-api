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

    @Transactional
    override fun save(applicationSrl: Long, imageTag: String): BuildJob {
        val buildJob = buildJobService.save(applicationSrl, imageTag)
        return buildJob
    }

}