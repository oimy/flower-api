package soia.flower.app.controller.vault

import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.vault.payloads.UserpassLoginPayload
import soia.flower.domain.service.vault.UserpassService

@RestController
@RequestMapping("/vault/auth/userpass")
class UserpassController(private val userpassService: UserpassService) {

    @PostMapping("/login")
    fun login(@RequestBody loginPayload: UserpassLoginPayload) =
        userpassService.login(loginPayload.username, loginPayload.password)

    @GetMapping("/list")
    fun list() =
        userpassService.list()

}