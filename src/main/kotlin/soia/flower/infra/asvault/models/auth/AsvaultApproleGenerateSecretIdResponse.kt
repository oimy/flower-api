package soia.flower.infra.asvault.models.auth

data class AsvaultApproleGenerateSecretIdResponse(
    val requestId: String,
    val leaseId: String,
    val renewable: Boolean,
    val data: Any?,
    val wrapInfo: WrappedSecretId,
    val warnings: Any?,
    val auth: Any?,
    val mountType: String,
) {
    data class WrappedSecretId(
        val token: String,
        val accessor: String,
        val ttl: Int,
        val creationTime: String,
        val creationPath: String,
        val wrappedAccessor: String,
    )
}