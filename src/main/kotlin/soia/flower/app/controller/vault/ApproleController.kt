package soia.flower.app.controller.vault

import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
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

}