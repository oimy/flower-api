package soia.flower.app.controller.build.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.build.values.BuildJob
import soia.flower.infra.database.dolphin.build.enums.BuildStep

data class BuildJobPayload(
    @field:Schema(description = "Build job SRL", example = "1")
    val srl: Long,
    @field:Schema(description = "Application SRL", example = "1")
    val applicationSrl: Long,
    @field:Schema(description = "Image tag")
    val imageTag: String,
    @field:Schema(description = "Build step")
    val step: BuildStep,
    @field:Schema(description = "Message")
    val message: String?,
    @field:Schema(description = "Started at")
    val startedAt: String,
    @field:Schema(description = "Ended at")
    val endedAt: String?,
) {

    constructor(job: BuildJob) : this(
        srl = job.srl,
        applicationSrl = job.applicationSrl,
        imageTag = job.imageTag,
        step = job.step,
        message = job.message,
        startedAt = job.startedAt.toString(),
        endedAt = job.endedAt?.toString(),
    )

}