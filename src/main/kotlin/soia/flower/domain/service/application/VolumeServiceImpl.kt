package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.Volume
import soia.flower.domain.service.application.values.VolumeSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.application.ApplicationVolumeEntity
import soia.flower.infra.database.dolphin.application.ApplicationVolumeRepository
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType

@Service
class VolumeServiceImpl(
    private val volumeRepository: ApplicationVolumeRepository,
    private val applicationRepository: ApplicationRepository,
) :
    VolumeService {

    @Transactional
    override fun saveAll(
        applicationEntity: ApplicationEntity,
        volumes: List<VolumeSave>,
    ): List<ApplicationVolumeEntity> {
        val volumeEntities = volumes.map { volume ->
            ApplicationVolumeEntity(
                application = applicationEntity,
                name = volume.name,
                sourceType = volume.sourceType,
                sourceName = volume.sourceName,
                sourceKey = volume.sourceKey,
            )
        }
        return volumeRepository.saveAll(volumeEntities)
    }

    @Transactional
    override fun save(
        applicationSrl: Long,
        name: String,
        sourceType: VolumeSourceType,
        sourceName: String,
        sourceKey: String,
    ) {
        val applicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()

        val volumeEntity = ApplicationVolumeEntity(
            application = applicationEntity,
            name = name,
            sourceType = sourceType,
            sourceName = sourceName,
            sourceKey = sourceKey,
        )
        volumeRepository.save(volumeEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllByApplication(applicationSrl: Long): List<Volume> =
        applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.volumes?.map { Volume(it) }
            ?: throw EntityNotFoundException()

    @Transactional
    override fun modify(
        applicationSrl: Long,
        volumeSrl: Long,
        name: String,
        sourceType: VolumeSourceType,
        sourceName: String,
        sourceKey: String,
    ) {
        val applicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val volumeEntity = applicationEntity.volumes.find { it.srl == volumeSrl }
            ?: throw EntityNotFoundException()

        volumeEntity.name = name
        volumeEntity.sourceType = sourceType
        volumeEntity.sourceName = sourceName
        volumeEntity.sourceKey = sourceKey
    }

    @Transactional
    override fun delete(applicationSrl: Long, volumeSrl: Long) {
        val applicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val volumeEntity = applicationEntity.volumes.find { it.srl == volumeSrl }
            ?: throw EntityNotFoundException()

        applicationEntity.volumes.remove(volumeEntity)
    }
}
