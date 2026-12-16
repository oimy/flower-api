package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.SecretStorage
import soia.flower.infra.database.dolphin.build.enums.SecretFormType

@Schema(description = "Secret storage information")
data class SecretStoragePayload(
    val name: String,
    val sourcePath: String,
    val formType: SecretFormType,
) {
    constructor(secret: SecretStorage) : this(
        name = secret.name,
        sourcePath = secret.sourcePath,
        formType = secret.formType
    )
}
