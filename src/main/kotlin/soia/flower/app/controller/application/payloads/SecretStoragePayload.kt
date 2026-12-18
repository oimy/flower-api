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
    val path: String,
    @field:Schema(description = "Secret file name")
    val fileName: String,
    @field:Schema(description = "Secret form type")
    val formType: SecretFormType,
) {

    constructor(secret: SecretStorage) : this(
        srl = secret.srl,
        name = secret.name,
        path = secret.path,
        fileName = secret.fileName,
        formType = secret.formType
    )

}
