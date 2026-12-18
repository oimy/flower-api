package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.SecretStoragePayload
import soia.flower.app.controller.application.payloads.SecretStorageSavePayload
import soia.flower.domain.service.application.SecretStorageService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
class SecretStorageController(
    private val secretStorageService: SecretStorageService,
) {

    @PostMapping("/{applicationSrl}/secret-storages")
    @Audited
    @Operation(summary = "Create secret storage", description = "Creates a new secret storage for an application")
    fun save(@PathVariable applicationSrl: Long, @RequestBody storage: SecretStorageSavePayload) {
        secretStorageService.save(
            applicationSrl,
            name = storage.name,
            path = storage.path,
            fileName = storage.fileName,
            formType = storage.formType
        )
    }

    @GetMapping("/{applicationSrl}/secret-storages")
    @Audited
    @Operation(summary = "Get secret storages", description = "Returns all secret storages for an application")
    fun findAllByApplication(@PathVariable applicationSrl: Long): List<SecretStoragePayload> =
        secretStorageService.findAllByApplication(applicationSrl).map { SecretStoragePayload(it) }

    @DeleteMapping("/{applicationSrl}/secret-storages/{secretStorageSrl}")
    @Audited
    @Operation(summary = "Delete secret storage", description = "Deletes a secret storage by its SRL")
    fun delete(@PathVariable applicationSrl: Long, @PathVariable secretStorageSrl: Long) {
        secretStorageService.delete(applicationSrl = applicationSrl, secretStorageSrl = secretStorageSrl)
    }

}
