package soia.flower.domain.service.deploy.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.deploy.ApplicationDeployJobEntity
import soia.flower.infra.database.dolphin.deploy.enums.DeployStep
import java.time.LocalDateTime
import java.util.*

data class DeployJob(
    val buildJobSrl: Long,
    val applicationSrl: Long,
    val status: JobStatus,
    val reason: String?,
    val step: DeployStep,
    val message: String?,
    val roleId: String,
    val secretId: String,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(job: ApplicationDeployJobEntity) : this(
        buildJobSrl = job.buildJob.srl,
        applicationSrl = job.application.srl,
        status = job.status,
        reason = job.reason,
        step = job.step,
        message = job.message,
        roleId = job.roleId,
        secretId = job.secretId,

        srl = job.srl,
        createdBy = job.createdBy,
        createdAt = job.createdAt,
        modifiedBy = job.modifiedBy,
        modifiedAt = job.modifiedAt,
    )

}