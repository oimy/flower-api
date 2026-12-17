package soia.flower.domain.service.build.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity
import soia.flower.infra.database.dolphin.build.enums.BuildStep
import java.time.LocalDateTime
import java.util.*

data class BuildJob(
    val applicationSrl: Long,
    val imageTag: String,
    val status: JobStatus,
    val reason: String?,
    val step: BuildStep,
    val message: String?,
    val startedAt: LocalDateTime?,
    val endedAt: LocalDateTime?,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(job: ApplicationBuildJobEntity) : this(
        applicationSrl = job.application.srl,
        imageTag = job.imageTag,
        status = job.status,
        reason = job.reason,
        step = job.step,
        message = job.message,
        startedAt = job.startedAt,
        endedAt = job.endedAt,

        srl = job.srl,
        createdBy = job.createdBy,
        createdAt = job.createdAt,
        modifiedBy = job.modifiedBy,
        modifiedAt = job.modifiedAt,
    )

}