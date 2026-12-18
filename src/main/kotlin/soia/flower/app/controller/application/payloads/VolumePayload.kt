package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.Volume
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType

@Schema(description = "Volume information")
data class VolumePayload(
    val srl: Long,
    val name: String,
    val sourceType: VolumeSourceType,
    val sourceName: String,
    val sourceKey: String,
) {

    constructor(volume: Volume) : this(
        srl = volume.srl,
        name = volume.name,
        sourceType = volume.sourceType,
        sourceName = volume.sourceName,
        sourceKey = volume.sourceKey,
    )

}
