package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.Container
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy

@Schema(description = "Container information")
data class ContainerPayload(
    val srl: Long,
    val deploymentSrl: Long,
    val name: String,
    val image: String,
    val imagePullPolicy: ImagePullPolicy,
    val initialized: Boolean,
    val entrypoints: List<String>,
    val args: List<String>,
    val resourceMap: MutableMap<String, Any>,
    val probeMap: MutableMap<String, Any>,
    val etcMap: MutableMap<String, Any>,
) {
    constructor(container: Container) : this(
        srl = container.srl,
        deploymentSrl = container.deploymentSrl,
        name = container.name,
        image = container.image,
        imagePullPolicy = container.imagePullPolicy,
        initialized = container.initialized,
        entrypoints = container.entrypoints,
        args = container.args,
        resourceMap = container.resourceMap,
        probeMap = container.probeMap,
        etcMap = container.etcMap,
    )
}
