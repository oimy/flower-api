package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.*
import soia.flower.domain.service.application.DeploymentService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
class DeploymentController(
    private val deploymentService: DeploymentService,
) {

    @PatchMapping("/{applicationSrl}/deployments")
    @Audited
    @Operation(summary = "Update deployment", description = "Updates deployment settings for an application")
    fun modify(@PathVariable applicationSrl: Long, @RequestBody deployment: DeploymentModifyPayload) {
        deploymentService.modify(
            applicationSrl = applicationSrl,
            replicaCount = deployment.replicas,
            terminationGracePeriodSeconds = deployment.terminationGracePeriodSeconds,
            etcMap = deployment.etcMap
        )
    }

    @GetMapping("/{applicationSrl}/deployments")
    fun findByApplication(@PathVariable applicationSrl: Long): DeploymentPayload =
        DeploymentPayload(deploymentService.findByApplication(applicationSrl))

    @PostMapping("/{applicationSrl}/deployments/{deploymentSrl}/containers")
    @Audited
    @Operation(summary = "Create container", description = "Creates a new container for an deployment")
    fun saveContainer(
        @PathVariable applicationSrl: Long,
        @PathVariable deploymentSrl: Long,
        @RequestBody container: ContainerSavePayload,
    ) =
        deploymentService.saveContainer(
            applicationSrl = applicationSrl,
            deploymentSrl = deploymentSrl,
            name = container.name,
            image = container.image,
            imagePullPolicy = container.imagePullPolicy,
            initialized = container.initialized,
            entrypoints = container.entrypoints,
            args = container.args,
            resourceMap = container.resourceMap,
            probeMap = container.probeMap,
            etcMap = container.etcMap,
        )

    @GetMapping("/{applicationSrl}/deployments/{deploymentSrl}/containers")
    @Operation(summary = "Get containers", description = "Gets all containers for an deployment")
    fun findAllContainers(
        @PathVariable applicationSrl: Long,
        @PathVariable deploymentSrl: Long,
    ): List<ContainerPayload> =
        deploymentService.findAllContainers(applicationSrl, deploymentSrl).map { ContainerPayload(it) }

    @PatchMapping("/{applicationSrl}/deployments/{deploymentSrl}/containers/{containerSrl}")
    @Audited
    @Operation(summary = "Update container", description = "Updates a container for an deployment")
    fun modifyContainer(
        @PathVariable applicationSrl: Long,
        @PathVariable deploymentSrl: Long,
        @PathVariable containerSrl: Long,
        @RequestBody container: ContainerModifyPayload,
    ) {
        deploymentService.modifyContainer(
            applicationSrl = applicationSrl,
            deploymentSrl = deploymentSrl,
            containerSrl = containerSrl,
            image = container.image,
            imagePullPolicy = container.imagePullPolicy,
            initialized = container.initialized,
            entrypoints = container.entrypoints,
            args = container.args,
            resourceMap = container.resourceMap,
            probeMap = container.probeMap,
            etcMap = container.etcMap,
        )
    }

    @DeleteMapping("/{applicationSrl}/deployments/{deploymentSrl}/containers/{containerSrl}")
    @Audited
    @Operation(summary = "Delete container", description = "Deletes a container for an deployment")
    fun deleteContainer(
        @PathVariable applicationSrl: Long,
        @PathVariable deploymentSrl: Long,
        @PathVariable containerSrl: Long,
    ) {
        deploymentService.deleteContainer(applicationSrl, deploymentSrl, containerSrl)
    }

}