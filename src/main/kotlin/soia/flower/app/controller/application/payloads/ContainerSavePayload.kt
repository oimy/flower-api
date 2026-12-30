package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy

data class ContainerSavePayload(
    @field:Schema(description = "Container name", example = "flower-api")
    val name: String,
    @field:Schema(description = "Container image", example = "soia/flower-api")
    val image: String,
    @field:Schema(description = "Image pull policy", example = "IF_NOT_PRESENT")
    val imagePullPolicy: ImagePullPolicy,
    @field:Schema(description = "Is it initContainer")
    val initialized: Boolean,
    @field:Schema(description = "Entrypoints", example = "[\"java\", \"-jar\", \"app.jar\"]")
    val entrypoints: List<String>,
    @field:Schema(description = "Arguments", example = "[\"--spring.profiles.active=prod\"]")
    val args: List<String>,
    @field:Schema(description = "Resource limits/requests map")
    val resourceMap: Map<String, Any>,
    @field:Schema(description = "Probe settings map")
    val probeMap: Map<String, Any>,
    @field:Schema(description = "Other settings map")
    val etcMap: Map<String, Any>,
)