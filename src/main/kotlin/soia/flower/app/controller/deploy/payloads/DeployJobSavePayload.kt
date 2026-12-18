package soia.flower.app.controller.deploy.payloads

data class DeployJobSavePayload(
    val buildJobSrl: Long,
    val applicationSrl: Long,
    val roleId: String,
    val secretId: String,
)