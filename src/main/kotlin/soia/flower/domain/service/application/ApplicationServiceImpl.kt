package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.Application
import soia.flower.domain.service.application.values.ApplicationFetch
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository

@Service
class ApplicationServiceImpl(
    private val applicationRepository: ApplicationRepository,
) :
    ApplicationService {

    @Transactional(propagation = Propagation.MANDATORY)
    override fun save(name: String, namespace: String, comment: String, version: String): ApplicationEntity {
        val applicationEntity = ApplicationEntity(
            name = name,
            namespace = namespace,
            comment = comment,
            version = version
        )

        return applicationRepository.save(applicationEntity)
    }

    @Transactional(readOnly = true)
    override fun findAll(): List<Application> =
        applicationRepository.findAllFetchEager().map { Application(it) }

    @Transactional(readOnly = true)
    override fun findBySrlFetch(srl: Long): ApplicationFetch =
        applicationRepository.findBySrlFetchEager(srl)?.let { ApplicationFetch(it) }
            ?: throw EntityNotFoundException()

    @Transactional(readOnly = true)
    override fun findByNameFetch(name: String): ApplicationFetch =
        applicationRepository.findByNameFetchEager(name)?.let { ApplicationFetch(it) }
            ?: throw EntityNotFoundException()

    @Transactional
    override fun delete(srl: Long) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(srl)
            ?: throw EntityNotFoundException()

        applicationRepository.delete(applicationEntity)
    }

}