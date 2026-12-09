package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.VolumeMount

@Schema(description = "Volume mount information")
data class VolumeMountPayload(
    val containerSrl: Long,
    val volumeSrl: Long,
    val path: String,
) {
    constructor(mount: VolumeMount) : this(
        containerSrl = mount.containerSrl,
        volumeSrl = mount.volumeSrl,
        path = mount.path
    )
}
