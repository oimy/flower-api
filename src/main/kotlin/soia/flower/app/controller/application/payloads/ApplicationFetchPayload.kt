package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.ApplicationFetch

@Schema(description = "Application detail information")
data class ApplicationFetchPayload(
    @field:Schema(description = "Application name")
    val name: String,
    @field:Schema(description = "Namespace")
    val namespace: String,
    @field:Schema(description = "Comment")
    val comment: String,
    @field:Schema(description = "Version")
    val version: String,

    @field:Schema(description = "Labels")
    val labels: List<LabelPayload>,
    @field:Schema(description = "Deployment details")
    val deployment: DeploymentFetchPayload?,
    @field:Schema(description = "Volumes")
    val volumes: List<VolumeFetchPayload>,
    @field:Schema(description = "Services")
    val services: List<ServicePayload>,
    @field:Schema(description = "Environments")
    val environments: List<EnvironmentPayload>,
    @field:Schema(description = "Secret storages")
    val secretStorages: List<SecretStoragePayload>,
    @field:Schema(description = "Project information")
    val project: ProjectPayload?,

    @field:Schema(description = "Serial number")
    val srl: Long,
) {
    constructor(app: ApplicationFetch) : this(
        name = app.name,
        namespace = app.namespace,
        comment = app.comment,
        version = app.version,
        labels = app.labels.map { LabelPayload(it) },
        deployment = app.deployment?.let { DeploymentFetchPayload(it) },
        volumes = app.volumes.map { VolumeFetchPayload(it) },
        services = app.services.map { ServicePayload(it) },
        environments = app.environments.map { EnvironmentPayload(it) },
        secretStorages = app.secretStorages.map { SecretStoragePayload(it) },
        project = app.project?.let { ProjectPayload(it) },
        srl = app.srl,
    )
}
