package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.Service
import soia.flower.domain.service.application.values.ServiceSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType

interface ServiceService {

    fun saveAll(applicationEntity: ApplicationEntity, services: List<ServiceSave>)

    fun save(
        applicationSrl: Long,
        name: String,
        serviceType: ServiceType,
        protocolType: ProtocolType,
        port: Short,
        targetPort: Short,
        nodePort: Short?,
    )

    fun findAllByApplication(applicationSrl: Long): List<Service>

    fun modify(
        applicationSrl: Long,
        serviceSrl: Long,
        serviceType: ServiceType,
        protocolType: ProtocolType,
        port: Short,
        targetPort: Short,
        nodePort: Short?,
    )

    fun delete(applicationSrl: Long, serviceSrl: Long)

}
