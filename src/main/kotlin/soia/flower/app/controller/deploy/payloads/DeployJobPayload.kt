package soia.flower.app.controller.deploy.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.app.utils.asOffset
import soia.flower.domain.service.deploy.values.DeployJob
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.deploy.enums.DeployStep
import java.time.OffsetDateTime

@Schema(description = "Deploy job")
data class DeployJobPayload(
    @field:Schema(description = "Deploy job srl")
    val srl: Long,
    @field:Schema(description = "Build job srl")
    val buildJobSrl: Long,
    @field:Schema(description = "Application srl")
    val applicationSrl: Long,
    @field:Schema(description = "Status")
    val status: JobStatus,
    @field:Schema(description = "Reason")
    val reason: String?,
    @field:Schema(description = "Deploy step")
    val step: DeployStep,
    @field:Schema(description = "Message")
    val message: String?,
    @field:Schema(description = "Role id")
    val roleId: String,
    @field:Schema(description = "Secret id")
    val secretId: String,
    @field:Schema(description = "Modified at")
    val modifiedAt: OffsetDateTime,
) {

    constructor(job: DeployJob) : this(
        srl = job.srl,
        buildJobSrl = job.buildJobSrl,
        applicationSrl = job.applicationSrl,
        status = job.status,
        reason = job.reason,
        step = job.step,
        message = job.message,
        roleId = job.roleId,
        secretId = job.secretId,
        modifiedAt = job.modifiedAt.asOffset()
    )

}