package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationVolumeMountEntity
import java.time.LocalDateTime
import java.util.*

data class VolumeMount(
    val containerSrl: Long,
    val volumeSrl: Long,
    val path: String,
    val subPath: String?,
    val readOnly: Boolean,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(mount: ApplicationVolumeMountEntity) : this(
        containerSrl = mount.container.srl,
        volumeSrl = mount.volume.srl,
        path = mount.path,
        subPath = mount.subPath,
        readOnly = mount.readOnly,

        srl = mount.srl,
        createdBy = mount.createdBy,
        createdAt = mount.createdAt,
        modifiedBy = mount.modifiedBy,
        modifiedAt = mount.modifiedAt
    )

}