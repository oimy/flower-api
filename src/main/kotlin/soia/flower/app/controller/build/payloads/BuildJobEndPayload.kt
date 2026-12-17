package soia.flower.app.controller.build.payloads

import io.swagger.v3.oas.annotations.media.Schema

data class BuildJobEndPayload(
    @field:Schema(description = "Message")
    val message: String,
)