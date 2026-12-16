package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.VolumeMount
import soia.flower.domain.service.application.values.VolumeMountSave
import soia.flower.infra.database.dolphin.application.*

@Service
class VolumeMountServiceImpl(
    private val volumeMountRepository: ApplicationVolumeMountRepository,
    private val containerRepository: ApplicationContainerRepository,
    private val volumeRepository: ApplicationVolumeRepository,
) :
    VolumeMountService {

    @Transactional(propagation = Propagation.MANDATORY)
    override fun saveAll(
        containerEntities: List<ApplicationContainerEntity>,
        volumeEntities: List<ApplicationVolumeEntity>,
        mounts: List<VolumeMountSave>,
    ): List<ApplicationVolumeMountEntity> {
        val containerEntityNameMap: Map<String, ApplicationContainerEntity> = containerEntities.associateBy { it.name }
        val volumeEntityNameMap: Map<String, ApplicationVolumeEntity> = volumeEntities.associateBy { it.name }

        val mountEntities: List<ApplicationVolumeMountEntity> = mounts.map { mount ->
            val containerEntity = containerEntityNameMap[mount.containerName] ?: throw EntityNotFoundException()
            val volumeEntity = volumeEntityNameMap[mount.volumeName] ?: throw EntityNotFoundException()
            ApplicationVolumeMountEntity(
                container = containerEntity,
                volume = volumeEntity,
                path = mount.path,
                subPath = mount.subPath,
                readOnly = mount.readOnly
            )
        }
        return volumeMountRepository.saveAll(mountEntities)
    }

    @Transactional
    override fun save(containerSrl: Long, volumeSrl: Long, path: String, subPath: String?, readOnly: Boolean) {
        val containerEntity = containerRepository.findByIdOrNull(containerSrl)
            ?: throw EntityNotFoundException()
        val volumeEntity = volumeRepository.findByIdOrNull(volumeSrl)
            ?: throw EntityNotFoundException()

        val mountEntity = ApplicationVolumeMountEntity(
            container = containerEntity,
            volume = volumeEntity,
            path = path,
            subPath = subPath,
            readOnly = readOnly
        )
        volumeMountRepository.save(mountEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllByVolume(volumeSrl: Long): List<VolumeMount> =
        volumeRepository.findByIdOrNull(volumeSrl)
            ?.let { volume -> volume.mounts.map { VolumeMount(it) } }
            ?: throw EntityNotFoundException()

    @Transactional
    override fun delete(volumeSrl: Long, mountSrl: Long) {
        val volumeEntity = volumeRepository.findByIdOrNull(volumeSrl)
            ?: throw EntityNotFoundException()
        val mountEntity = volumeEntity.mounts.find { it.srl == mountSrl }
            ?: throw EntityNotFoundException()

        volumeEntity.mounts.remove(mountEntity)
    }


}