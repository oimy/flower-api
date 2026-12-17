package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Min

data class DeploymentModifyPayload(
    @field:Schema(description = "Replica count", example = "1")
    @field:Min(1)
    val replicas: Int,
    @field:Schema(description = "Termination grace period seconds", example = "30")
    val terminationGracePeriodSeconds: Int,
    @field:Schema(description = "Other settings map")
    val etcMap: Map<String, Any>,
)