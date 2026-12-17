package soia.flower.domain.service.application.values

data class DeploymentSave(
    val replicas: Int,
    val terminationGracePeriodSeconds: Int,
)