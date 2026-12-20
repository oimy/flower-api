package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.ApplicationCreatePayload
import soia.flower.app.controller.application.payloads.ApplicationFetchPayload
import soia.flower.app.controller.application.payloads.ApplicationPayload
import soia.flower.domain.service.application.ApplicationService
import soia.flower.domain.service.studio.ApplicationArgumentService
import soia.flower.domain.service.studio.ApplicationStudioService
import soia.flower.domain.service.studio.values.ApplicationCreation
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
@Tag(name = "Application", description = "Application management APIs")
class ApplicationController(
    private val studioService: ApplicationStudioService,
    private val argumentService: ApplicationArgumentService,
    private val applicationService: ApplicationService,
) {

    @PostMapping
    @Audited
    @Operation(summary = "Create application", description = "Creates a new application with the given details")
    fun create(@RequestBody application: ApplicationCreatePayload) {
        val creation: ApplicationCreation = argumentService.makeDefaultCreation(
            name = application.name,
            namespace = application.namespace,
            comment = application.comment,
            version = application.version,
            replicaCount = application.replicaCount,
            internalPort = application.internalPort,
            externalPort = application.externalPort,
            projectName = application.projectName,
            projectOwner = application.projectOwner,
            projectBranch = application.projectBranch,
            dockerfilePath = application.dockerfilePath,
            entrypoints = application.entrypoints,
            args = application.args
        )
        studioService.create(creation)
    }

    @GetMapping
    @Operation(summary = "Find all applications", description = "Retrieves a list of all applications")
    fun findAll(): List<ApplicationPayload> =
        applicationService.findAll().map { ApplicationPayload(it) }

    @GetMapping("/{applicationSrl}")
    @Operation(summary = "Find application by SRL", description = "Retrieves a single application by its serial number")
    fun findBySrl(@PathVariable applicationSrl: Long): ApplicationFetchPayload =
        ApplicationFetchPayload(applicationService.findBySrlFetch(applicationSrl))

    @GetMapping("/name")
    @Operation(summary = "Find application by name", description = "Retrieves a single application by its name")
    fun findByName(@RequestParam name: String): ApplicationFetchPayload =
        ApplicationFetchPayload(applicationService.findByNameFetch(name))

    @DeleteMapping("/{applicationSrl}")
    @Audited
    @Operation(summary = "Delete application", description = "Deletes an application by its serial number")
    fun delete(@PathVariable applicationSrl: Long) =
        applicationService.delete(applicationSrl)

}