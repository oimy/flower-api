package soia.flower.app.controller.application.payloads

import soia.flower.domain.service.application.values.Deployment

data class DeploymentPayload(
    val srl: Long,
    val replicaCount: Int,
    val etcMap: Map<String, Any>,
) {

    constructor(deployment: Deployment) : this(
        srl = deployment.srl,
        replicaCount = deployment.replicaCount,
        etcMap = deployment.etcMap,
    )

}