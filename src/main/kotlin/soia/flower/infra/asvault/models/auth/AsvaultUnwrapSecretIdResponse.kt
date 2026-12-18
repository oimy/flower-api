package soia.flower.infra.asvault.models.auth


data class AsvaultUnwrapSecretIdResponse(
    val requestId: String,
    val leaseId: String,
    val renewable: Boolean,
    val leaseDuration: Int,
    val data: UnwrappedSecretId,
    val wrapInfo: Any?,
    val warnings: Any?,
    val auth: Any?,
    val mountType: String,
) {

    data class UnwrappedSecretId(
        val secretId: String,
        val secretIdAccessor: String,
        val secretIdNumUses: Int,
        val secretIdTtl: Int,
    )

}