package soia.flower.app.controller.build.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.infra.database.dolphin.build.enums.BuildStep

data class BuildJobProgressPayload(
    @field:Schema(description = "Build step", example = "BUILD, PUSH")
    val step: BuildStep,
    @field:Schema(description = "Message")
    val message: String? = null,
)