package soia.flower.app.controller.deploy.payloads

import soia.flower.infra.database.dolphin.deploy.enums.DeployStep

data class DeployJobProgressPayload(
    val step: DeployStep,
    val message: String?,
)