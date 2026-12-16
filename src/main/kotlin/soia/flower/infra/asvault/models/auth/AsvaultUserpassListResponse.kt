package soia.flower.infra.asvault.models.auth

data class AsvaultUserpassListResponse(
    val data: UserNameList,
) {
    data class UserNameList(
        val keys: List<String>,
    )
}