package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.SecretStorage
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.application.ApplicationSecretStorageEntity
import soia.flower.infra.database.dolphin.application.ApplicationSecretStorageRepository
import soia.flower.infra.database.dolphin.application.enums.SecretFormType

@Service
class SecretStorageServiceImpl(
    private val applicationRepository: ApplicationRepository,
    private val secretStorageRepository: ApplicationSecretStorageRepository,
) :
    SecretStorageService {

    @Transactional
    override fun save(
        applicationSrl: Long,
        name: String,
        path: String,
        fileName: String,
        formType: SecretFormType,
    ) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()

        val secretEntity = ApplicationSecretStorageEntity(
            application = applicationEntity,
            name = name,
            path = path,
            fileName = fileName,
            formType = formType,
        )
        secretStorageRepository.save(secretEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllByApplication(applicationSrl: Long): List<SecretStorage> {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val secretStorageEntities: List<ApplicationSecretStorageEntity> =
            secretStorageRepository.findAllByApplication(applicationEntity)
        return secretStorageEntities.map { SecretStorage(it) }
    }

    @Transactional
    override fun modify(
        srl: Long,
        name: String,
        path: String,
        fileName: String,
        formType: SecretFormType,
    ) {
        val secretStorageEntity: ApplicationSecretStorageEntity = secretStorageRepository.findByIdOrNull(srl)
            ?: throw EntityNotFoundException()

        secretStorageEntity.name = name
        secretStorageEntity.path = path
        secretStorageEntity.fileName = fileName
        secretStorageEntity.formType = formType
    }

    @Transactional
    override fun delete(applicationSrl: Long, secretStorageSrl: Long) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()

        applicationEntity.secretStorages.removeIf { it.srl == secretStorageSrl }
    }

}