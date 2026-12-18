package soia.flower.app.controller.vault.payloads

data class ApproleLoginPayload(
    val roleId: String,
    val secretId: String,
)