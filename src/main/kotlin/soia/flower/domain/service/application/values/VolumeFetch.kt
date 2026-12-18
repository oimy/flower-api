package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationVolumeEntity
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType
import java.time.LocalDateTime
import java.util.*

data class VolumeFetch(
    val name: String,
    val sourceType: VolumeSourceType,
    val sourceName: String,
    val sourceKey: String,

    val mounts: List<VolumeMount>,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(volume: ApplicationVolumeEntity) : this(
        name = volume.name,
        sourceType = volume.sourceType,
        sourceName = volume.sourceName,
        sourceKey = volume.sourceKey,

        mounts = volume.mounts.map { VolumeMount(it) },

        srl = volume.srl,
        createdBy = volume.createdBy,
        createdAt = volume.createdAt,
        modifiedBy = volume.modifiedBy,
        modifiedAt = volume.modifiedAt
    )

}