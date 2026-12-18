package soia.flower.domain.service.application.values

import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType

data class VolumeSave(
    val name: String,
    val sourceType: VolumeSourceType,
    val sourceName: String,
    val sourceKey: String,
)