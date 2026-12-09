package soia.flower.domain.service.application.values

import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType

data class ServiceSave(
    val name: String,
    val serviceType: ServiceType,
    val protocolType: ProtocolType,
    val port: Short,
    val targetPort: Short,
    val nodePort: Short?,
)