package soia.flower.infra.asvault.apis.auth

import org.springframework.http.HttpMethod
import soia.flower.infra.asvault.AsvaultApi
import soia.flower.infra.asvault.AsvaultClient
import soia.flower.infra.asvault.models.auth.AsvaultUserpassListResponse
import soia.flower.infra.asvault.models.auth.AsvaultUserpassLoginResponse
import soia.flower.infra.asvault.models.auth.AsvaultUserpassReadResponse

class AsvaultUserpass(client: AsvaultClient) : AsvaultApi(client) {

    fun login(username: String, password: String) = request(
        method = HttpMethod.POST,
        path = "/auth/userpass/login/$username",
        responseType = AsvaultUserpassLoginResponse::class
    )
        .body("password", password)
        .build()

    fun read(username: String, token: String) = request(
        method = HttpMethod.GET,
        path = "/auth/userpass/users/$username",
        responseType = AsvaultUserpassReadResponse::class
    )
        .token(token)
        .build()

    fun list(token: String) = request(
        method = HttpMethod.GET,
        path = "/auth/userpass/users",
        responseType = AsvaultUserpassListResponse::class
    )
        .query("list", true)
        .token(token)
        .build()

    fun updatePolicies(username: String, policies: List<String>, token: String) = request(
        method = HttpMethod.POST,
        path = "/auth/userpass/users/$username/policies"
    )
        .token(token)
        .body("token_policies", policies)
        .build()

}