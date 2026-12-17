package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.VolumeMount

@Schema(description = "Volume mount information")
data class VolumeMountPayload(
    val srl: Long,
    val containerSrl: Long,
    val volumeSrl: Long,
    val path: String,
    val subPath: String?,
    val readOnly: Boolean,
) {
    constructor(mount: VolumeMount) : this(
        srl = mount.srl,
        containerSrl = mount.containerSrl,
        volumeSrl = mount.volumeSrl,
        path = mount.path,
        subPath = mount.subPath,
        readOnly = mount.readOnly,
    )
}
