package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.VolumeFetch
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType

@Schema(description = "Volume information")
data class VolumeFetchPayload(
    @field:Schema(description = "Volume srl")
    val srl: Long,
    @field:Schema(description = "Volume name")
    val name: String,
    @field:Schema(description = "Volume source type")
    val sourceType: VolumeSourceType,
    @field:Schema(description = "Volume source name")
    val sourceName: String,
    @field:Schema(description = "Volume source key")
    val sourceKey: String,
    @field:Schema(description = "Volume mounts")
    val mounts: List<VolumeMountPayload>,
) {

    constructor(volume: VolumeFetch) : this(
        srl = volume.srl,
        name = volume.name,
        sourceType = volume.sourceType,
        sourceName = volume.sourceName,
        sourceKey = volume.sourceKey,
        mounts = volume.mounts.map { VolumeMountPayload(it) }
    )

}
