package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Min

data class DeploymentModifyPayload(
    @field:Schema(description = "Replica count", example = "1")
    @field:Min(1)
    val replicaCount: Int,
    val etcMap: Map<String, Any>,
)