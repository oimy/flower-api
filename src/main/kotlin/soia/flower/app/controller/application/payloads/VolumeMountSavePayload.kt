package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Volume mount information")
data class VolumeMountSavePayload(
    val containerSrl: Long,
    val volumeSrl: Long,
    val path: String,
    val subPath: String?,
    val readOnly: Boolean,
)