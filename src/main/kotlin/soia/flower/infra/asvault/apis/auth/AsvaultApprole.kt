package soia.flower.infra.asvault.apis.auth

import org.springframework.http.HttpMethod
import soia.flower.infra.asvault.AsvaultApi
import soia.flower.infra.asvault.AsvaultClient
import soia.flower.infra.asvault.models.auth.*

class AsvaultApprole(client: AsvaultClient) : AsvaultApi(client) {

    fun upsert(roleName: String, token: String, detail: Map<String, Any> = mapOf()) = request(
        method = HttpMethod.POST,
        path = "/auth/approle/role/$roleName"
    )
        .token(token)
        .body(detail)
        .build()

    fun read(roleName: String, token: String) = request(
        method = HttpMethod.GET,
        path = "/auth/approle/role/$roleName",
        responseType = AsvaultApproleReadResponse::class
    )
        .token(token)
        .build()

    fun list(token: String) = request(
        method = HttpMethod.GET,
        path = "/auth/approle/role",
        responseType = AsvaultApproleListResponse::class
    )
        .query("list", true)
        .token(token)
        .build()

    fun delete(roleName: String, token: String) = request(
        method = HttpMethod.DELETE,
        path = "/auth/approle/role/$roleName",
    )
        .token(token)
        .build()

    fun updatePolicies(roleName: String, policies: List<String>, token: String) = request(
        method = HttpMethod.POST,
        path = "/auth/approle/role/$roleName/policies"
    )
        .token(token)
        .body("token_policies", policies)
        .build()

    fun readRoleId(roleName: String, token: String) = request(
        method = HttpMethod.GET,
        path = "/auth/approle/role/$roleName/role-id",
        responseType = AsvaultApproleReadRoleIdResponse::class
    )
        .token(token)
        .build()

    fun generateWrappedSecretId(roleName: String, ttl: Int, token: String) = request(
        method = HttpMethod.POST,
        path = "/auth/approle/role/$roleName/secret-id",
        responseType = AsvaultApproleGenerateSecretIdResponse::class
    )
        .header("X-Vault-Wrap-TTL", ttl.toString())
        .token(token)
        .build()

    fun unwrapSecretId(wrappedSecretId: String, token: String) = request(
        method = HttpMethod.POST,
        path = "/sys/wrapping/unwrap",
        responseType = AsvaultUnwrapSecretIdResponse::class
    )
        .body("token", wrappedSecretId)
        .token(token)
        .build()

    fun login(roleId: String, secretId: String) = request(
        method = HttpMethod.POST,
        path = "/auth/approle/login",
        responseType = AsvaultApproleLoginResponse::class
    )
        .body("role_id", roleId)
        .body("secret_id", secretId)
        .build()

}