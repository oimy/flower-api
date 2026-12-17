package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.SecretStorage
import soia.flower.infra.database.dolphin.application.enums.SecretFormType

@Schema(description = "Secret storage information")
data class SecretStoragePayload(
    @field:Schema(description = "Secret storage srl")
    val srl: Long,
    @field:Schema(description = "Secret name")
    val name: String,
    @field:Schema(description = "Secret source path")
    val sourcePath: String,
    @field:Schema(description = "Secret form type")
    val formType: SecretFormType,
) {

    constructor(secret: SecretStorage) : this(
        srl = secret.srl,
        name = secret.name,
        sourcePath = secret.sourcePath,
        formType = secret.formType
    )

}
