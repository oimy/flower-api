package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.infra.database.dolphin.application.enums.SecretFormType

@Schema(description = "Secret storage save information")
data class SecretStorageSavePayload(
    @field:Schema(description = "Secret name")
    val name: String,
    @field:Schema(description = "Secret storage source path")
    val path: String,
    @field:Schema(description = "Secret file name")
    val fileName: String,
    @field:Schema(description = "Secret data form type")
    val formType: SecretFormType,
)