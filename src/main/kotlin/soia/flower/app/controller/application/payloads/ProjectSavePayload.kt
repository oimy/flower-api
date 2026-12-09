package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.ProjectSave

data class ProjectSavePayload(
    @field:Schema(description = "Project name", example = "flower")
    val name: String,
    @field:Schema(description = "Project owner (Git)", example = "soia-org")
    val owner: String,
    @field:Schema(description = "Project branch (Git)", example = "main")
    val branch: String,
    @field:Schema(description = "Path to the Dockerfile", example = "./Dockerfile")
    val dockerfilePath: String,
)