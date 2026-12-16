package soia.flower.app.controller.vault

import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.vault.payloads.ApplicationApproleCreatePayload
import soia.flower.domain.service.vault.ApplicationService
import soia.flower.infra.asvault.auditor.annotations.Asvault

@RestController("VaultApplicationController")
@RequestMapping("/vault/application")
class ApplicationController(
    private val applicationService: ApplicationService,
) {

    @PostMapping("/{name}")
    @Asvault
    fun create(
        @PathVariable name: String,
        @RequestBody application: ApplicationApproleCreatePayload,
    ) =
        applicationService.create(name = name, usernames = application.usernames)

    @GetMapping("/list")
    @Asvault
    fun list() =
        applicationService.list()

    @DeleteMapping("/{name}")
    @Asvault
    fun delete(@PathVariable name: String) =
        applicationService.delete(name = name)

}