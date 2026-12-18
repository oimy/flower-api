package soia.flower.app.controller.vault

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import soia.flower.domain.service.vault.SecretService
import soia.flower.infra.asvault.auditor.annotations.Asvault

@RestController
@RequestMapping("/vault/secret")
class SecretController(
    private val secretService: SecretService,
) {

    @GetMapping
    @Asvault
    fun read(@RequestParam path: String) =
        secretService.read(path = path)

}