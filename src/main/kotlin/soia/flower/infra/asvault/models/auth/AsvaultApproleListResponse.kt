package soia.flower.infra.asvault.models.auth

data class AsvaultApproleListResponse(
    val auth: Any?,
    val warnings: Any?,
    val wrapInfo: Any?,
    val data: ApproleList,
    val leaseDuration: Int,
    val renewable: Boolean,
    val leaseId: String,
) {
    data class ApproleList(
        val keys: List<String>,
    )
}