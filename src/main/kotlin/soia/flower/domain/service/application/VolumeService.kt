package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.Volume
import soia.flower.domain.service.application.values.VolumeSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationVolumeEntity
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType

interface VolumeService {

    fun saveAll(applicationEntity: ApplicationEntity, volumes: List<VolumeSave>): List<ApplicationVolumeEntity>

    fun save(applicationSrl: Long, name: String, sourceType: VolumeSourceType, sourceName: String, sourceKey: String)

    fun findAllByApplication(applicationSrl: Long): List<Volume>

    fun modify(
        applicationSrl: Long,
        volumeSrl: Long,
        name: String,
        sourceType: VolumeSourceType,
        sourceName: String,
        sourceKey: String,
    )

    fun delete(applicationSrl: Long, volumeSrl: Long)

}
