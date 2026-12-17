package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.DeploymentFetch

@Schema(description = "Deployment detail information")
data class DeploymentFetchPayload(
    @field:Schema(description = "Deployment srl")
    val srl: Long,
    @field:Schema(description = "Replicas")
    val replicas: Int,
    @field:Schema(description = "Termination grace period seconds")
    val terminationGracePeriodSeconds: Int,
    @field:Schema(description = "Other settings map")
    val etcMap: Map<String, Any>,
    @field:Schema(description = "Containers")
    val containers: List<ContainerPayload>,
) {
    constructor(deployment: DeploymentFetch) : this(
        srl = deployment.srl,
        replicas = deployment.replicas,
        terminationGracePeriodSeconds = deployment.terminationGracePeriodSeconds,
        etcMap = deployment.etcMap,
        containers = deployment.containers.map { ContainerPayload(it) }
    )
}
