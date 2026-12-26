package soia.flower.app.controller.build.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.app.utils.asOffset
import soia.flower.domain.service.build.values.BuildJob
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.enums.BuildStep
import java.time.OffsetDateTime

data class BuildJobPayload(
    @field:Schema(description = "Build job SRL", example = "1")
    val srl: Long,
    @field:Schema(description = "Application SRL", example = "1")
    val applicationSrl: Long,
    @field:Schema(description = "Image tag")
    val imageTag: String,
    @field:Schema(description = "Status")
    val status: JobStatus,
    @field:Schema(description = "Reason")
    val reason: String?,
    @field:Schema(description = "Build step")
    val step: BuildStep,
    @field:Schema(description = "Message")
    val message: String?,
    @field:Schema(description = "Started at")
    val startedAt: OffsetDateTime?,
    @field:Schema(description = "Ended at")
    val endedAt: OffsetDateTime?,
    @field:Schema(description = "Created at")
    val createdAt: OffsetDateTime,
    @field:Schema(description = "Modified at")
    val modifiedAt: OffsetDateTime,
) {

    constructor(job: BuildJob) : this(
        srl = job.srl,
        applicationSrl = job.applicationSrl,
        imageTag = job.imageTag,
        status = job.status,
        reason = job.reason,
        step = job.step,
        message = job.message,
        startedAt = job.startedAt?.asOffset(),
        endedAt = job.endedAt?.asOffset(),
        createdAt = job.createdAt.asOffset(),
        modifiedAt = job.modifiedAt.asOffset()
    )

}