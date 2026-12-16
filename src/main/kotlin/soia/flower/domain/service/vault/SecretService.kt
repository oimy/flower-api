package soia.flower.domain.service.vault

import soia.flower.infra.asvault.models.sys.AsvaultSecretCreateResponse
import soia.flower.infra.asvault.models.sys.AsvaultSecretReadResponse

interface SecretService {

    fun create(path: String, data: Map<String, Any>): AsvaultSecretCreateResponse

    fun read(path: String): AsvaultSecretReadResponse

    fun delete(path: String)

}