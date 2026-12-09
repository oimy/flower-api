package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.ServiceSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.application.ApplicationServiceEntity
import soia.flower.infra.database.dolphin.application.ApplicationServiceRepository
import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType
import soia.flower.domain.service.application.values.Service as ServiceValue

@Service
class ServiceServiceImpl(
    private val serviceRepository: ApplicationServiceRepository,
    private val applicationRepository: ApplicationRepository,
) :
    ServiceService {

    @Transactional
    override fun saveAll(applicationEntity: ApplicationEntity, services: List<ServiceSave>) {
        val serviceEntities = services.map { service ->
            ApplicationServiceEntity(
                application = applicationEntity,
                name = service.name,
                serviceType = service.serviceType,
                protocolType = service.protocolType,
                port = service.port,
                targetPort = service.targetPort,
                nodePort = service.nodePort
            )
        }
        serviceRepository.saveAll(serviceEntities)
    }

    @Transactional
    override fun save(
        applicationSrl: Long,
        name: String,
        serviceType: ServiceType,
        protocolType: ProtocolType,
        port: Short,
        targetPort: Short,
        nodePort: Short?,
    ) {
        val applicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()

        val serviceEntity = ApplicationServiceEntity(
            application = applicationEntity,
            name = name,
            serviceType = serviceType,
            protocolType = protocolType,
            port = port,
            targetPort = targetPort,
            nodePort = nodePort
        )
        serviceRepository.save(serviceEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllByApplication(applicationSrl: Long): List<ServiceValue> =
        applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.services?.map { ServiceValue(it) }
            ?: throw EntityNotFoundException()

    @Transactional
    override fun modify(
        applicationSrl: Long,
        serviceSrl: Long,
        serviceType: ServiceType,
        protocolType: ProtocolType,
        port: Short,
        targetPort: Short,
        nodePort: Short?,
    ) {
        val applicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val serviceEntity = applicationEntity.services.find { it.srl == serviceSrl }
            ?: throw EntityNotFoundException()

        serviceEntity.serviceType = serviceType
        serviceEntity.protocolType = protocolType
        serviceEntity.port = port
        serviceEntity.targetPort = targetPort
        serviceEntity.nodePort = nodePort
    }

    @Transactional
    override fun delete(applicationSrl: Long, serviceSrl: Long) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val serviceEntity = applicationEntity.services.find { it.srl == serviceSrl }
            ?: throw EntityNotFoundException()

        applicationEntity.services.remove(serviceEntity)
    }

}
