package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.VolumeFetch
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType

@Schema(description = "Volume information")
data class VolumeFetchPayload(
    val srl: Long,
    val name: String,
    val sourceType: VolumeSourceType,
    val source: String,
    val mounts: List<VolumeMountPayload>,
) {

    constructor(volume: VolumeFetch) : this(
        srl = volume.srl,
        name = volume.name,
        sourceType = volume.sourceType,
        source = volume.source,
        mounts = volume.mounts.map { VolumeMountPayload(it) }
    )

}
