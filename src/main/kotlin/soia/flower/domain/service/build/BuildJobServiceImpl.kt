package soia.flower.domain.service.build

import jakarta.persistence.EntityNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.build.values.BuildJob
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobRepository
import soia.flower.infra.database.dolphin.build.enums.BuildStep
import java.time.LocalDateTime

@Service
class BuildJobServiceImpl(
    private val buildJobRepository: ApplicationBuildJobRepository,
    private val applicationRepository: ApplicationRepository,
) :
    BuildJobService {

    @Transactional
    override fun save(applicationSrl: Long, imageTag: String): BuildJob {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val buildJobEntity = ApplicationBuildJobEntity(application = applicationEntity, imageTag = imageTag)

        return BuildJob(buildJobRepository.save(buildJobEntity))
    }

    @Transactional
    override fun pollPending(): BuildJob? {
        val jobSrl: Long = buildJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked()
            ?: return null
        val jobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(jobSrl)
            ?: throw EntityNotFoundException()

        jobEntity.progress()
        jobEntity.startedAt = LocalDateTime.now()
        return BuildJob(jobEntity)
    }

    @Transactional(readOnly = true)
    override fun findBySrl(srl: Long): BuildJob =
        buildJobRepository.findByIdOrNull(srl)
            ?.let { BuildJob(it) }
            ?: throw EntityNotFoundException()

    @Transactional(readOnly = true)
    override fun findAllByOrderByModifiedAtDesc(): List<BuildJob> =
        buildJobRepository.findAllByOrderByModifiedAtDesc()
            .map { BuildJob(it) }

    @Transactional(readOnly = true)
    override fun findAllByStatus(status: JobStatus): List<BuildJob> =
        buildJobRepository.findAllByStatus(status)
            .map { BuildJob(it) }

    @Transactional
    override fun start(srl: Long) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()
        check(buildJobEntity.status == JobStatus.PENDING)

        buildJobEntity.progress()
        buildJobEntity.startedAt = LocalDateTime.now()
    }

    @Transactional
    override fun progress(srl: Long, step: BuildStep, message: String?) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        buildJobEntity.step = step
        buildJobEntity.message = message
    }

    @Transactional
    override fun success(srl: Long) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        buildJobEntity.success()
        buildJobEntity.endedAt = LocalDateTime.now()
    }

    @Transactional
    override fun fail(srl: Long, reason: String) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        buildJobEntity.fail(reason)
        buildJobEntity.endedAt = LocalDateTime.now()
    }

}