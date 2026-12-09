package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.EnvironmentPayload
import soia.flower.app.controller.application.payloads.EnvironmentSavePayload
import soia.flower.domain.service.application.EnvironmentService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
@Tag(name = "Application Environment", description = "Application environment management APIs")
class EnvironmentController(
    private val environmentService: EnvironmentService,
) {

    @PostMapping("/{applicationSrl}/environments")
    @Audited
    @Operation(summary = "Update environments", description = "Updates all environment variables for an application")
    fun save(
        @PathVariable applicationSrl: Long,
        @RequestBody environment: EnvironmentSavePayload,
    ) {
        environmentService.save(
            applicationSrl,
            name = environment.name,
            label = environment.label,
            value = environment.value
        )
    }

    @GetMapping("/{applicationSrl}/environments")
    @Operation(summary = "Get environments", description = "Returns all environment variables for an application")
    fun findAll(@PathVariable applicationSrl: Long): List<EnvironmentPayload> =
        environmentService.findAllByApplication(applicationSrl).map { EnvironmentPayload(it) }

    @DeleteMapping("/{applicationSrl}/environments/{environmentSrl}")
    @Audited
    @Operation(summary = "Delete environment", description = "Deletes an environment variable by its SRL")
    fun delete(
        @PathVariable applicationSrl: Long,
        @PathVariable environmentSrl: Long,
    ) =
        environmentService.delete(applicationSrl = applicationSrl, environmentSrl = environmentSrl)

}
