package soia.flower.domain.service.vault

import org.springframework.stereotype.Service
import soia.flower.infra.asvault.AsvaultClient
import soia.flower.infra.asvault.models.auth.AsvaultUserpassListResponse
import soia.flower.infra.asvault.models.auth.AsvaultUserpassLoginResponse
import soia.flower.infra.asvault.models.auth.AsvaultUserpassReadResponse

@Service
class UserpassServiceImpl(
    private val asvaultClient: AsvaultClient,
    private val tokenService: TokenService,
) : UserpassService {

    override fun login(username: String, password: String): String {
        val loginResponse: AsvaultUserpassLoginResponse = asvaultClient.userpass
            .login(username = username, password = password)
            .execute()

        return loginResponse.auth.clientToken
    }

    override fun list(): AsvaultUserpassListResponse =
        asvaultClient.userpass
            .list(token = tokenService.getOrThrows())
            .execute()

    override fun assignPolicy(name: String, policyName: String) {
        val user: AsvaultUserpassReadResponse = asvaultClient.userpass
            .read(username = name, token = tokenService.getOrThrows())
            .execute()
        if (user.data.tokenPolicies.contains(policyName)) {
            return
        }

        val newPolicies: List<String> = user.data.tokenPolicies + listOf(policyName)
        asvaultClient.userpass
            .updatePolicies(username = name, policies = newPolicies, token = tokenService.getOrThrows())
            .execute()
    }

    override fun removePolicy(name: String, policyName: String) {
        val user: AsvaultUserpassReadResponse = asvaultClient.userpass
            .read(username = name, token = tokenService.getOrThrows())
            .execute()
        if (!user.data.tokenPolicies.contains(policyName)) {
            return
        }

        val newPolicies: List<String> = user.data.tokenPolicies - listOf(policyName).toSet()
        asvaultClient.userpass
            .updatePolicies(username = name, policies = newPolicies, token = tokenService.getOrThrows())
            .execute()
    }

}