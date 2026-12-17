package soia.flower.domain.service.build

import jakarta.persistence.EntityNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.build.values.BuildJob
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository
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

    @Transactional(readOnly = true)
    override fun findAllByOrderByModifiedAtDesc(): List<BuildJob> =
        buildJobRepository.findAllByOrderByModifiedAtDesc()
            .map { BuildJob(it) }

    @Transactional(readOnly = true)
    override fun getPendingJobs(): List<BuildJob> =
        buildJobRepository.findAllByStep(BuildStep.PENDING)
            .map { BuildJob(it) }

    @Transactional
    override fun download(srl: Long) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        buildJobEntity.step = BuildStep.DOWNLOAD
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
    override fun done(srl: Long, message: String) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        buildJobEntity.step = BuildStep.DONE
        buildJobEntity.message = message
        buildJobEntity.endedAt = LocalDateTime.now()
    }

    @Transactional
    override fun error(srl: Long, message: String) {
        val buildJobEntity: ApplicationBuildJobEntity = buildJobRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        buildJobEntity.step = BuildStep.ERROR
        buildJobEntity.message = message
        buildJobEntity.endedAt = LocalDateTime.now()
    }

}