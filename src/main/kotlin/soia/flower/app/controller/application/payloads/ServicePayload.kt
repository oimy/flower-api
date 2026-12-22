package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.Service
import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType

@Schema(description = "Service information")
data class ServicePayload(
    @field:Schema(description = "Service srl")
    val srl: Long,
    @field:Schema(description = "Service name")
    val name: String,
    @field:Schema(description = "Service type")
    val serviceType: ServiceType,
    @field:Schema(description = "Protocol type")
    val protocolType: ProtocolType,
    @field:Schema(description = "Port")
    val port: Short,
    @field:Schema(description = "Target port")
    val targetPort: Short,
    @field:Schema(description = "Node port")
    val nodePort: Short?,
) {
    constructor(service: Service) : this(
        srl = service.srl,
        name = service.name,
        serviceType = service.serviceType,
        protocolType = service.protocolType,
        port = service.port,
        targetPort = service.targetPort,
        nodePort = service.nodePort
    )
}
