package soia.flower.app.controller.application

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
    fun save(@PathVariable applicationSrl: Long, @RequestBody storage: SecretStorageSavePayload) {
        secretStorageService.save(
            applicationSrl,
            name = storage.name,
            sourcePath = storage.sourcePath,
            formType = storage.formType
        )
    }

    @GetMapping("/{applicationSrl}/secret-storages")
    @Audited
    fun findAllByApplication(@PathVariable applicationSrl: Long): List<SecretStoragePayload> =
        secretStorageService.findAllByApplication(applicationSrl).map { SecretStoragePayload(it) }

    @DeleteMapping("/{applicationSrl}/secret-storages/{secretStorageSrl}")
    @Audited
    fun delete(@PathVariable applicationSrl: Long, @PathVariable secretStorageSrl: Long) {
        secretStorageService.delete(applicationSrl = applicationSrl, secretStorageSrl = secretStorageSrl)
    }

}
