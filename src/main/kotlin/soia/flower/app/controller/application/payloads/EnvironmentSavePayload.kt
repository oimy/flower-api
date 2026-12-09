package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.EnvironmentSave

data class EnvironmentSavePayload(
    @field:Schema(description = "Environment variable name", example = "SPRING_PROFILES_ACTIVE")
    val name: String,
    @field:Schema(description = "Environment variable label (description)", example = "Profile active")
    val label: String,
    @field:Schema(description = "Environment variable value", example = "prod")
    val value: String,
) {
    fun toValue() = EnvironmentSave(
        name = name,
        label = label,
        value = value,
    )
}
