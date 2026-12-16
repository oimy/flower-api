package soia.flower.domain.service.vault

import org.springframework.stereotype.Service
import soia.flower.infra.asvault.auditor.AsvaultTokenContextHolder
import soia.flower.infra.asvault.exceptions.VaultAuthorizationException

@Service
class TokenServiceImpl : TokenService {

    override fun getOrThrows(): String = AsvaultTokenContextHolder
        .getToken()
        ?: throw VaultAuthorizationException("token is not found")

}