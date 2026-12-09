package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.ServiceModifyPayload
import soia.flower.app.controller.application.payloads.ServicePayload
import soia.flower.app.controller.application.payloads.ServiceSavePayload
import soia.flower.domain.service.application.ServiceService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
@Tag(name = "Application Service", description = "Application service management APIs")
class ServiceController(
    private val serviceService: ServiceService,
) {

    @PostMapping("/{applicationSrl}/services")
    @Audited
    fun save(@PathVariable applicationSrl: Long, @RequestBody service: ServiceSavePayload) {
        serviceService.save(
            applicationSrl = applicationSrl,
            name = service.name,
            serviceType = service.serviceType,
            protocolType = service.protocolType,
            port = service.port,
            targetPort = service.targetPort,
            nodePort = service.nodePort
        )
    }

    @PatchMapping("/{applicationSrl}/services/{serviceSrl}")
    @Audited
    @Operation(summary = "Update services", description = "Updates all services for an application")
    fun modify(
        @PathVariable applicationSrl: Long, @PathVariable serviceSrl: Long, @RequestBody service: ServiceModifyPayload,
    ) {
        serviceService.modify(
            applicationSrl = applicationSrl,
            serviceSrl = serviceSrl,
            serviceType = service.serviceType,
            protocolType = service.protocolType,
            port = service.port,
            targetPort = service.targetPort,
            nodePort = service.nodePort
        )
    }

    @GetMapping("/{applicationSrl}/services")
    @Audited
    @Operation(summary = "Get services", description = "Gets all services for an application")
    fun findAllByApplication(@PathVariable applicationSrl: Long): List<ServicePayload> =
        serviceService.findAllByApplication(applicationSrl = applicationSrl).map { ServicePayload(it) }

    @DeleteMapping("/{applicationSrl}/services/{serviceSrl}")
    @Audited
    @Operation(summary = "Delete services", description = "Deletes all services for an application")
    fun delete(@PathVariable applicationSrl: Long, @PathVariable serviceSrl: Long) {
        serviceService.delete(applicationSrl = applicationSrl, serviceSrl = serviceSrl)
    }

}
