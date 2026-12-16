package soia.flower.domain.service.vault

import org.springframework.stereotype.Service
import soia.flower.infra.asvault.AsvaultClient
import soia.flower.infra.asvault.models.sys.AsvaultSecretCreateResponse
import soia.flower.infra.asvault.models.sys.AsvaultSecretReadResponse

@Service
class SecretServiceImpl(
    private val asvaultClient: AsvaultClient,
    private val tokenService: TokenService,
) :
    SecretService {

    override fun create(path: String, data: Map<String, Any>): AsvaultSecretCreateResponse =
        asvaultClient.secret
            .create(path = path, data = data, token = tokenService.getOrThrows())
            .execute()

    override fun read(path: String): AsvaultSecretReadResponse =
        asvaultClient.secret
            .read(path = path, token = tokenService.getOrThrows())
            .execute()

    override fun delete(path: String) {
        this.getAllSubPaths(rootPath = path)
            .forEach { subPath ->
                asvaultClient.secret
                    .deleteMetadata(path = subPath, token = tokenService.getOrThrows())
                    .execute()
            }
    }

    private fun getAllSubPaths(rootPath: String): List<String> {
        val (directoryPaths, subPaths) = asvaultClient.secret
            .list(path = rootPath, token = tokenService.getOrThrows())
            .execute()
            .data.keys.partition { it.endsWith("/") }

        val secretPaths = subPaths.map { rootPath + "/" + it.removePrefix("/") }
        if (directoryPaths.isEmpty()) {
            return secretPaths
        }

        val subSecretPaths = directoryPaths.flatMap {
            val directoryName = it.removeSuffix("/")
            getAllSubPaths(rootPath = "$rootPath/$directoryName")
        }
        return secretPaths + subSecretPaths
    }

}