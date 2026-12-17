package soia.flower.app.controller.build.payloads

import io.swagger.v3.oas.annotations.media.Schema

data class BuildJobFailPayload(
    @field:Schema(description = "Failed reason")
    val reason: String,
)