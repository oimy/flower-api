package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.Environment
import soia.flower.domain.service.application.values.EnvironmentSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationEnvironmentEntity
import soia.flower.infra.database.dolphin.application.ApplicationEnvironmentRepository
import soia.flower.infra.database.dolphin.application.ApplicationRepository

@Service
class EnvironmentServiceImpl(
    private val environmentRepository: ApplicationEnvironmentRepository,
    private val applicationRepository: ApplicationRepository,
) :
    EnvironmentService {

    @Transactional
    override fun saveAll(applicationEntity: ApplicationEntity, environments: List<EnvironmentSave>) {
        val environmentEntities = environments.map { environment ->
            ApplicationEnvironmentEntity(
                application = applicationEntity,
                name = environment.name,
                label = environment.label,
                value = environment.value
            )
        }
        environmentRepository.saveAll(environmentEntities)
    }

    @Transactional
    override fun save(applicationSrl: Long, name: String, label: String, value: String) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()

        val environmentEntity = ApplicationEnvironmentEntity(
            application = applicationEntity,
            name = name,
            label = label,
            value = value
        )
        environmentRepository.save(environmentEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllByApplication(applicationSrl: Long): List<Environment> =
        applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.let { application -> application.environments.map { Environment(it) } }
            ?: throw EntityNotFoundException()

    @Transactional
    override fun delete(applicationSrl: Long, environmentSrl: Long) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val environmentEntity = applicationEntity.environments.find { it.srl == environmentSrl }
            ?: throw EntityNotFoundException()

        applicationEntity.environments.remove(environmentEntity)
    }
}
