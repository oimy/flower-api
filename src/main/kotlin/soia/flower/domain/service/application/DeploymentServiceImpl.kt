package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.Container
import soia.flower.domain.service.application.values.ContainerSave
import soia.flower.domain.service.application.values.Deployment
import soia.flower.infra.database.dolphin.application.*
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy

@Service
class DeploymentServiceImpl(
    private val deploymentRepository: ApplicationDeploymentRepository,
    private val applicationRepository: ApplicationRepository,
) :
    DeploymentService {

    @Transactional
    override fun save(
        applicationEntity: ApplicationEntity,
        replicas: Int,
        terminationGracePeriodSeconds: Int,
        containers: List<ContainerSave>,
    ): ApplicationDeploymentEntity {
        val deploymentEntity = ApplicationDeploymentEntity(
            application = applicationEntity,
            replicas = replicas,
            terminationGracePeriodSeconds = terminationGracePeriodSeconds,
            etcMap = mapOf(),
        )
        val containerEntities = containers.map { container ->
            ApplicationContainerEntity(
                deployment = deploymentEntity,
                name = container.name,
                image = container.image,
                imagePullPolicy = container.imagePullPolicy,
                entrypoints = container.entrypoints.toMutableList(),
                args = container.args.toMutableList(),
                resourceMap = container.resourceMap.toMutableMap(),
                probeMap = container.probeMap.toMutableMap(),
                etcMap = container.etcMap.toMutableMap(),
            )
        }
        deploymentEntity.containers.addAll(containerEntities)
        return deploymentRepository.save(deploymentEntity)
    }

    @Transactional(readOnly = true)
    override fun findByApplication(applicationSrl: Long): Deployment =
        applicationRepository.findBySrlFetchEager(applicationSrl)?.deployment?.let { Deployment(it) }
            ?: throw EntityNotFoundException()

    @Transactional
    override fun modify(
        applicationSrl: Long,
        replicaCount: Int,
        terminationGracePeriodSeconds: Int,
        etcMap: Map<String, Any>,
    ) {
        val applicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val deploymentEntity: ApplicationDeploymentEntity? = applicationEntity.deployment
        check(deploymentEntity != null) { "Deployment not found" }

        deploymentEntity.replicas = replicaCount
        deploymentEntity.terminationGracePeriodSeconds = terminationGracePeriodSeconds
        deploymentEntity.etcMap = etcMap
    }

    @Transactional
    override fun saveContainer(
        applicationSrl: Long,
        deploymentSrl: Long,
        name: String,
        image: String,
        imagePullPolicy: ImagePullPolicy,
        initialized: Boolean,
        entrypoints: List<String>,
        args: List<String>,
        resourceMap: Map<String, Any>,
        probeMap: Map<String, Any>,
        etcMap: Map<String, Any>,
    ) {
        val deploymentEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.deployment
            ?: throw EntityNotFoundException()
        require(deploymentEntity.srl == deploymentSrl) { "Deployment not found or not belong to this application" }

        val containerEntity = ApplicationContainerEntity(
            deployment = deploymentEntity,
            name = name,
            image = image,
            imagePullPolicy = imagePullPolicy,
            initialized = initialized,
            entrypoints = entrypoints.toMutableList(),
            args = args.toMutableList(),
            resourceMap = resourceMap.toMutableMap(),
            probeMap = probeMap.toMutableMap(),
            etcMap = etcMap.toMutableMap(),
        )
        deploymentEntity.containers.add(containerEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllContainers(
        applicationSrl: Long,
        deploymentSrl: Long,
    ): List<Container> {
        val deploymentEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.deployment
            ?: throw EntityNotFoundException()
        require(deploymentEntity.srl == deploymentSrl) { "Deployment not found or not belong to this application" }

        return deploymentEntity.containers.map { Container(it) }
    }

    @Transactional
    override fun modifyContainer(
        applicationSrl: Long,
        deploymentSrl: Long,
        containerSrl: Long,
        image: String,
        imagePullPolicy: ImagePullPolicy,
        initialized: Boolean,
        entrypoints: List<String>,
        args: List<String>,
        resourceMap: Map<String, Any>,
        probeMap: Map<String, Any>,
        etcMap: Map<String, Any>,
    ) {
        val deploymentEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.deployment
            ?: throw EntityNotFoundException()
        require(deploymentEntity.srl == deploymentSrl) { "Deployment not found or not belong to this application" }

        val containerEntity = deploymentEntity.containers.find { it.srl == containerSrl }
            ?: throw EntityNotFoundException()

        containerEntity.image = image
        containerEntity.imagePullPolicy = imagePullPolicy
        containerEntity.initialized = initialized
        containerEntity.entrypoints.clear()
        containerEntity.entrypoints.addAll(entrypoints)
        containerEntity.args.clear()
        containerEntity.args.addAll(args)
        containerEntity.resourceMap.clear()
        containerEntity.resourceMap.putAll(resourceMap)
        containerEntity.probeMap.clear()
        containerEntity.probeMap.putAll(probeMap)
        containerEntity.etcMap.clear()
        containerEntity.etcMap.putAll(etcMap)
    }

    @Transactional
    override fun deleteContainer(applicationSrl: Long, deploymentSrl: Long, containerSrl: Long) {
        val deploymentEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.deployment
            ?: throw EntityNotFoundException()
        require(deploymentEntity.srl == deploymentSrl) { "Deployment not found or not belong to this application" }

        val containerEntity = deploymentEntity.containers.find { it.srl == containerSrl }
            ?: throw EntityNotFoundException()

        deploymentEntity.containers.remove(containerEntity)
    }

}