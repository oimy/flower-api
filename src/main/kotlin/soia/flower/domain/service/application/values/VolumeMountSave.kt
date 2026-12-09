package soia.flower.domain.service.application.values

data class VolumeMountSave(
    val containerName: String,
    val volumeName: String,
    val path: String,
)