package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.Environment

@Schema(description = "Environment information")
data class EnvironmentPayload(
    val srl: Long,
    val name: String,
    val label: String,
    val value: String,
) {
    constructor(environment: Environment) : this(
        srl = environment.srl,
        name = environment.name,
        label = environment.label,
        value = environment.value
    )
}
