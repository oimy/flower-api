package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationServiceEntity
import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType
import java.time.LocalDateTime
import java.util.*

data class Service(
    val applicationSrl: Long,
    val name: String,
    val serviceType: ServiceType,
    val protocolType: ProtocolType,
    val port: Short,
    val targetPort: Short,
    val nodePort: Short?,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(service: ApplicationServiceEntity) : this(
        applicationSrl = service.application.srl,
        name = service.name,
        serviceType = service.serviceType,
        protocolType = service.protocolType,
        port = service.port,
        targetPort = service.targetPort,
        nodePort = service.nodePort,

        srl = service.srl,
        createdBy = service.createdBy,
        createdAt = service.createdAt,
        modifiedBy = service.modifiedBy,
        modifiedAt = service.modifiedAt
    )

}