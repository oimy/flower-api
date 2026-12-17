package soia.flower.domain.service.studio

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.*
import soia.flower.domain.service.studio.values.ApplicationCreation
import soia.flower.infra.database.dolphin.application.ApplicationDeploymentEntity
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationVolumeEntity

@Service
class ApplicationStudioServiceImpl(
    private val applicationService: ApplicationService,
    private val labelService: LabelService,
    private val serviceService: ServiceService,
    private val environmentService: EnvironmentService,
    private val deploymentService: DeploymentService,
    private val volumeService: VolumeService,
    private val volumeMountService: VolumeMountService,
    private val projectService: ProjectService,
) :
    ApplicationStudioService {

    @Transactional
    override fun create(creation: ApplicationCreation) {
        with(creation) {
            val applicationEntity: ApplicationEntity = applicationService.save(
                name = name,
                namespace = namespace,
                comment = comment,
                version = version
            )

            labelService.saveAll(applicationEntity = applicationEntity, labels = labels)
            serviceService.saveAll(applicationEntity = applicationEntity, services = services)
            environmentService.saveAll(applicationEntity = applicationEntity, environments = environments)

            val deploymentEntity: ApplicationDeploymentEntity = deploymentService.save(
                applicationEntity = applicationEntity,
                replicas = deployment.replicas,
                terminationGracePeriodSeconds = deployment.terminationGracePeriodSeconds,
                containers = containers
            )
            val volumeEntities: List<ApplicationVolumeEntity> = volumeService.saveAll(
                applicationEntity = applicationEntity,
                volumes = volumes
            )
            volumeMountService.saveAll(
                containerEntities = deploymentEntity.containers,
                volumeEntities = volumeEntities,
                mounts = volumeMounts
            )
            projectService.save(applicationEntity = applicationEntity, project = creation.project)
        }
    }

}