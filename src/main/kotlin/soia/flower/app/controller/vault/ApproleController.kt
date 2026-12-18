package soia.flower.app.controller.vault

import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.vault.payloads.ApproleLoginPayload
import soia.flower.app.controller.vault.payloads.ApproleWrappedIdPayload
import soia.flower.domain.service.vault.ApproleService
import soia.flower.infra.asvault.auditor.annotations.Asvault

@RestController
@RequestMapping("/vault/auth/approle")
class ApproleController(
    private val approleService: ApproleService,
) {

    @PostMapping("/{name}/role-id")
    @Asvault
    fun getRoleId(
        @PathVariable name: String,
    ) =
        approleService.getRoleId(name = name)

    @PostMapping("/{name}/secret-id")
    @Asvault
    fun getSecretId(
        @PathVariable name: String,
    ) =
        approleService.generateWrappedSecretId(name = name)

    @PostMapping("/login")
    fun login(
        @RequestBody loginPayload: ApproleLoginPayload,
    ): String =
        approleService.login(roleId = loginPayload.roleId, secretId = loginPayload.secretId)

    @PostMapping("/unwrap")
    @Asvault
    fun unwrap(
        @RequestBody wrappedId: ApproleWrappedIdPayload,
    ): String =
        approleService.unwrapSecretId(wrappedSecretId = wrappedId.secretId)

}