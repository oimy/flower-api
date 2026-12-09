package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationEnvironmentEntity
import java.time.LocalDateTime
import java.util.*

data class Environment(
    val applicationSrl: Long,
    val name: String,
    val label: String,
    val value: String,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(environment: ApplicationEnvironmentEntity) : this(
        applicationSrl = environment.application.srl,
        name = environment.name,
        label = environment.label,
        value = environment.value,

        srl = environment.srl,
        createdBy = environment.createdBy,
        createdAt = environment.createdAt,
        modifiedBy = environment.modifiedBy,
        modifiedAt = environment.modifiedAt
    )

}