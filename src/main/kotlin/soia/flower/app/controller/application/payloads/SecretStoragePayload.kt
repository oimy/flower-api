package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.SecretStorage

@Schema(description = "Secret storage information")
data class SecretStoragePayload(
    val name: String,
    val sourcePath: String,
    val mountPath: String,
) {
    constructor(ss: SecretStorage) : this(
        name = ss.name,
        sourcePath = ss.sourcePath,
        mountPath = ss.mountPath
    )
}
