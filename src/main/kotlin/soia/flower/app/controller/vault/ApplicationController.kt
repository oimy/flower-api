package soia.flower.app.controller.vault

import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.vault.payloads.ApplicationApproleCreatePayload
import soia.flower.domain.service.vault.ApplicationService

@RestController("VaultApplicationController")
@RequestMapping("/vault/application")
class ApplicationController(
    private val applicationService: ApplicationService,
) {

    @PostMapping("/{name}")
    fun create(
        @PathVariable name: String,
        @RequestBody application: ApplicationApproleCreatePayload,
    ) =
        applicationService.create(name = name, usernames = application.usernames)

    @GetMapping("/list")
    fun list() =
        applicationService.list()

    @DeleteMapping("/{name}")
    fun delete(@PathVariable name: String) =
        applicationService.delete(name = name)

}