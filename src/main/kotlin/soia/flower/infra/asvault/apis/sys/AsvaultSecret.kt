package soia.flower.infra.asvault.apis.sys

import org.springframework.http.HttpMethod
import soia.flower.infra.asvault.AsvaultApi
import soia.flower.infra.asvault.AsvaultClient
import soia.flower.infra.asvault.AsvaultRequest
import soia.flower.infra.asvault.models.sys.AsvaultSecretCreateResponse
import soia.flower.infra.asvault.models.sys.AsvaultSecretListResponse
import soia.flower.infra.asvault.models.sys.AsvaultSecretReadResponse

class AsvaultSecret(
    private val mountPath: String,
    client: AsvaultClient,
) :
    AsvaultApi(client) {

    fun create(path: String, data: Map<String, Any>, token: String) =
        this.request(
            method = HttpMethod.POST,
            path = "$mountPath/data$path",
            responseType = AsvaultSecretCreateResponse::class
        )
            .body("data", data)
            .token(token)
            .build()

    fun read(path: String, token: String, version: Int? = null): AsvaultRequest<AsvaultSecretReadResponse> {
        val request = this.request(
            method = HttpMethod.GET,
            path = "$mountPath/data$path",
            responseType = AsvaultSecretReadResponse::class
        )
            .token(token)

        if (version != null) {
            request.query("version", version)
        }

        return request.build()
    }

    fun list(path: String, token: String): AsvaultRequest<AsvaultSecretListResponse> {
        return this.request(
            method = HttpMethod.GET,
            path = "$mountPath/metadata$path",
            responseType = AsvaultSecretListResponse::class
        )
            .query("list", true)
            .token(token)
            .build()
    }

    fun deleteMetadata(path: String, token: String) =
        this.request(
            method = HttpMethod.DELETE,
            path = "$mountPath/metadata$path"
        )
            .token(token)
            .build()

}