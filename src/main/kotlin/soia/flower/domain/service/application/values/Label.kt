package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationLabelEntity
import soia.flower.infra.database.dolphin.application.enums.LabelLocationType
import java.time.LocalDateTime
import java.util.*

data class Label(
    val applicationSrl: Long,
    val locationType: LabelLocationType,
    val field: String,
    val value: String,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(label: ApplicationLabelEntity) : this(
        applicationSrl = label.application.srl,
        locationType = label.locationType,
        field = label.field,
        value = label.value,

        srl = label.srl,
        createdBy = label.createdBy,
        createdAt = label.createdAt,
        modifiedBy = label.modifiedBy,
        modifiedAt = label.modifiedAt,
    )

}