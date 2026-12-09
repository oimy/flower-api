package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.ServiceSave
import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType

data class ServiceSavePayload(
    @field:Schema(description = "Service name", example = "http")
    val name: String,
    @field:Schema(description = "Service type", example = "CLUSTER_IP")
    val serviceType: ServiceType,
    @field:Schema(description = "Protocol type", example = "TCP")
    val protocolType: ProtocolType,
    @field:Schema(description = "Port number", example = "80")
    val port: Short,
    @field:Schema(description = "Target port number", example = "8080")
    val targetPort: Short,
    @field:Schema(description = "Node port number", example = "30000", nullable = true)
    val nodePort: Short?,
)