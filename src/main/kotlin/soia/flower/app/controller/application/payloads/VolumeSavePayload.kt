package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType

data class VolumeSavePayload(
    @field:Schema(description = "Volume name", example = "config-volume")
    val name: String,
    @field:Schema(description = "Volume source type", example = "CONFIG_MAP")
    val sourceType: VolumeSourceType,
    @field:Schema(description = "Volume source (name or path)", example = "flower-config")
    val sourceName: String,
    @field:Schema(description = "Volume source key", example = "application.yml")
    val sourceKey: String,
)