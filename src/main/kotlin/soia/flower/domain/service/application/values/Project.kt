package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationProjectEntity
import java.time.LocalDateTime
import java.util.*

data class Project(
    val name: String,
    val owner: String,
    val branch: String,
    val dockerfilePath: String,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(project: ApplicationProjectEntity) : this(
        name = project.name,
        owner = project.owner,
        branch = project.branch,
        dockerfilePath = project.dockerfilePath,

        srl = project.srl,
        createdBy = project.createdBy,
        createdAt = project.createdAt,
        modifiedBy = project.modifiedBy,
        modifiedAt = project.modifiedAt,
    )

}