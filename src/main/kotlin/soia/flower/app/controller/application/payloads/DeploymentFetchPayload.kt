package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.DeploymentFetch

@Schema(description = "Deployment detail information")
data class DeploymentFetchPayload(
    val srl: Long,
    val replicaCount: Int,
    val containers: List<ContainerPayload>,
) {
    constructor(deployment: DeploymentFetch) : this(
        srl = deployment.srl,
        replicaCount = deployment.replicaCount,
        containers = deployment.containers.map { ContainerPayload(it) }
    )
}
