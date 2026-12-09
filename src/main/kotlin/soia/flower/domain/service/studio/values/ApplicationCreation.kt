package soia.flower.domain.service.studio.values

import soia.flower.domain.service.application.values.*

data class ApplicationCreation(
    val name: String,
    val namespace: String,
    val comment: String,
    val version: String,
    val labels: List<LabelSave>,
    val deployment: DeploymentSave,
    val containers: List<ContainerSave>,
    val volumes: List<VolumeSave>,
    val volumeMounts: List<VolumeMountSave>,
    val services: List<ServiceSave>,
    val environments: List<EnvironmentSave>,
    val project: ProjectSave,
)