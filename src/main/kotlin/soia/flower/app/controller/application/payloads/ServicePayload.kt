package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.Service

@Schema(description = "Service information")
data class ServicePayload(
    val srl: Long,
    val name: String,
    val serviceType: String,
    val protocolType: String,
    val port: Short,
    val targetPort: Short,
    val nodePort: Short?,
) {
    constructor(service: Service) : this(
        srl = service.srl,
        name = service.name,
        serviceType = service.serviceType.name,
        protocolType = service.protocolType.name,
        port = service.port,
        targetPort = service.targetPort,
        nodePort = service.nodePort
    )
}
