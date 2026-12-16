package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.VolumeMount
import soia.flower.domain.service.application.values.VolumeMountSave
import soia.flower.infra.database.dolphin.application.ApplicationContainerEntity
import soia.flower.infra.database.dolphin.application.ApplicationVolumeEntity
import soia.flower.infra.database.dolphin.application.ApplicationVolumeMountEntity

interface VolumeMountService {

    fun saveAll(
        containerEntities: List<ApplicationContainerEntity>,
        volumeEntities: List<ApplicationVolumeEntity>,
        mounts: List<VolumeMountSave>,
    ): List<ApplicationVolumeMountEntity>

    fun save(containerSrl: Long, volumeSrl: Long, path: String, subPath: String?, readOnly: Boolean)

    fun findAllByVolume(volumeSrl: Long): List<VolumeMount>

    fun delete(volumeSrl: Long, mountSrl: Long)

}
