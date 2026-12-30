package soia.flower.domain.service.deploy

import jakarta.persistence.EntityNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.deploy.values.DeployJob
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobRepository
import soia.flower.infra.database.dolphin.deploy.ApplicationDeployJobEntity
import soia.flower.infra.database.dolphin.deploy.ApplicationDeployJobRepository
import soia.flower.infra.database.dolphin.deploy.enums.DeployStep
import java.time.LocalDateTime

@Service
class DeployJobServiceImpl(
    private val deployJobRepository: ApplicationDeployJobRepository,
    private val buildJobRepository: ApplicationBuildJobRepository,
    private val applicationRepository: ApplicationRepository,
) :
    DeployJobService {

    @Transactional
    override fun save(buildJobSrl: Long, applicationSrl: Long, roleId: String, secretId: String) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(buildJobSrl)
            ?: throw EntityNotFoundException()
        val applicationEntity: ApplicationEntity = applicationRepository.findByIdOrNull(applicationSrl)
            ?: throw EntityNotFoundException()
        val deployJobEntity = ApplicationDeployJobEntity(
            buildJob = buildJobEntity,
            application = applicationEntity,
            roleId = roleId,
            secretId = secretId
        )

        deployJobRepository.save(deployJobEntity)
    }

    @Transactional
    override fun pollPending(): DeployJob? {
        val jobSrl: Long = deployJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked()
            ?: return null
        val jobEntity: ApplicationDeployJobEntity = deployJobRepository.findByIdOrNull(jobSrl)
            ?: throw EntityNotFoundException()

        jobEntity.progress()
        jobEntity.startedAt = LocalDateTime.now()
        return DeployJob(jobEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllByOrderByModifiedAtDesc(): List<DeployJob> =
        deployJobRepository.findAllByOrderByModifiedAtDesc().map { DeployJob(it) }

    @Transactional(readOnly = true)
    override fun findAllByStatus(status: JobStatus): List<DeployJob> =
        deployJobRepository.findAllByStatus(status).map { DeployJob(it) }

    @Deprecated("")
    @Transactional
    override fun start(srl: Long) {
        val deployJobEntity: ApplicationDeployJobEntity = deployJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        deployJobEntity.progress()
    }

    @Transactional
    override fun progress(
        srl: Long,
        step: DeployStep,
        message: String?,
    ) {
        val deployJobEntity: ApplicationDeployJobEntity = deployJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        deployJobEntity.step = step
        deployJobEntity.message = message
    }

    @Transactional
    override fun success(srl: Long) {
        val deployJobEntity: ApplicationDeployJobEntity = deployJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        deployJobEntity.success()
        deployJobEntity.endedAt = LocalDateTime.now()
    }

    @Transactional
    override fun fail(srl: Long, reason: String) {
        val deployJobEntity: ApplicationDeployJobEntity = deployJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        deployJobEntity.fail(reason)
        deployJobEntity.endedAt = LocalDateTime.now()
    }

}