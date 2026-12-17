package soia.flower.app.controller.build.payloads

import io.swagger.v3.oas.annotations.media.Schema

data class BuildJobSavePayload(
    @field:Schema(description = "Application SRL", example = "1")
    val applicationSrl: Long,
    @field:Schema(description = "Image tag")
    val imageTag: String,
)