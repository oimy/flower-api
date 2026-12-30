package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.Container
import soia.flower.domain.service.application.values.ContainerSave
import soia.flower.domain.service.application.values.Deployment
import soia.flower.infra.database.dolphin.application.ApplicationDeploymentEntity
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy


interface DeploymentService {

    fun save(
        applicationEntity: ApplicationEntity,
        replicas: Int,
        terminationGracePeriodSeconds: Int,
        containers: List<ContainerSave>,
    ): ApplicationDeploymentEntity

    fun findByApplication(applicationSrl: Long): Deployment

    fun modify(applicationSrl: Long, replicaCount: Int, terminationGracePeriodSeconds: Int, etcMap: Map<String, Any>)

    fun saveContainer(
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
    )

    fun findAllContainers(applicationSrl: Long, deploymentSrl: Long): List<Container>

    fun modifyContainer(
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
    )

    fun deleteContainer(applicationSrl: Long, deploymentSrl: Long, containerSrl: Long)

}