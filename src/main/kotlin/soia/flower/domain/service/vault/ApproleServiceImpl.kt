package soia.flower.domain.service.vault

import org.springframework.stereotype.Service
import soia.flower.infra.asvault.AsvaultClient
import soia.flower.infra.asvault.models.auth.AsvaultApproleGenerateSecretIdResponse
import soia.flower.infra.asvault.models.auth.AsvaultApproleListResponse
import soia.flower.infra.asvault.models.auth.AsvaultApproleReadResponse
import soia.flower.infra.asvault.models.auth.AsvaultApproleReadRoleIdResponse

@Service
class ApproleServiceImpl(
    private val asvaultClient: AsvaultClient,
    private val tokenService: TokenService,
) :
    ApproleService {

    override fun create(name: String) {
        asvaultClient.approle.upsert(
            roleName = name,
            token = tokenService.getOrThrows(),
            detail = mapOf(
                "token_type" to "batch",
                "token_policies" to listOf("default"),
                "bind_secret_id" to true,
            )
        )
            .execute()
    }

    override fun unwrapSecretId(wrappedSecretId: String): String =
        asvaultClient.approle
            .unwrapSecretId(
                wrappedSecretId = wrappedSecretId,
                token = tokenService.getOrThrows(),
            )
            .execute()
            .data.secretId

    override fun login(roleId: String, secretId: String): String =
        asvaultClient.approle
            .login(roleId = roleId, secretId = secretId)
            .execute()
            .auth.clientToken

    override fun getRoleId(name: String): AsvaultApproleReadRoleIdResponse =
        asvaultClient.approle
            .readRoleId(roleName = name, token = tokenService.getOrThrows())
            .execute()


    override fun generateWrappedSecretId(name: String): AsvaultApproleGenerateSecretIdResponse =
        asvaultClient.approle
            .generateWrappedSecretId(
                roleName = name,
                token = tokenService.getOrThrows(),
                ttl = 600,
            )
            .execute()

    override fun removePolicy(name: String, policyName: String) {
        val approle: AsvaultApproleReadResponse = asvaultClient.approle
            .read(roleName = name, token = tokenService.getOrThrows())
            .execute()
        if (!approle.data.tokenPolicies.contains(policyName)) {
            return
        }

        val newPolicies: List<String> = approle.data.tokenPolicies - listOf(policyName).toSet()
        asvaultClient.approle
            .updatePolicies(roleName = name, newPolicies, token = tokenService.getOrThrows())
            .execute()
    }

    override fun read(name: String): AsvaultApproleReadResponse =
        asvaultClient.approle
            .read(roleName = name, token = tokenService.getOrThrows())
            .execute()

    override fun list(): AsvaultApproleListResponse =
        asvaultClient.approle
            .list(token = tokenService.getOrThrows())
            .execute()

    override fun assignPolicy(name: String, policyName: String) {
        val approle = this.read(name = name)
        if (approle.data.tokenPolicies.contains(policyName)) {
            return
        }

        val newPolicies: List<String> = approle.data.tokenPolicies + listOf(policyName)
        asvaultClient.approle
            .updatePolicies(roleName = name, policies = newPolicies, token = tokenService.getOrThrows())
            .execute()
    }

    override fun delete(name: String) {
        asvaultClient.approle
            .delete(roleName = name, token = tokenService.getOrThrows())
            .execute()
    }

}