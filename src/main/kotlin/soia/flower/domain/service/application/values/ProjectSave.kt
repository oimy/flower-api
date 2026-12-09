package soia.flower.domain.service.application.values

data class ProjectSave(
    val name: String,
    val owner: String,
    val branch: String,
    val dockerfilePath: String,
)