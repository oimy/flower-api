package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import java.time.LocalDateTime
import java.util.*

data class Application(
    val name: String,
    val namespace: String,
    val comment: String,
    val version: String,

    val deployment: Deployment?,
    val project: Project?,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(application: ApplicationEntity) : this(
        name = application.name,
        namespace = application.namespace,
        comment = application.comment,
        version = application.version,

        deployment = application.deployment?.let { Deployment(it) },
        project = application.project?.let { Project(it) },

        srl = application.srl,
        createdBy = application.createdBy,
        createdAt = application.createdAt,
        modifiedBy = application.modifiedBy,
        modifiedAt = application.modifiedAt
    )

}