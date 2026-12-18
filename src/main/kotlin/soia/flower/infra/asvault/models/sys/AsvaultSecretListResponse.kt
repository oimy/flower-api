package soia.flower.infra.asvault.models.sys

data class AsvaultSecretListResponse(
    val requestId: String,
    val leaseId: String,
    val renewable: Boolean,
    val leaseDuration: Int,
    val data: SecretList,
    val wrapInfo: Any?,
    val warnings: Any?,
    val auth: Any?,
    val mountType: String,
) {
    data class SecretList(
        val keys: List<String>,
    )
}