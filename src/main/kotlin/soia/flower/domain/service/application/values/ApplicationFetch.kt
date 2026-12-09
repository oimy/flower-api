package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import java.time.LocalDateTime
import java.util.*

data class ApplicationFetch(
    val name: String,
    val namespace: String,
    val comment: String,
    val version: String,

    val labels: List<Label>,
    val deployment: DeploymentFetch?,
    val volumes: List<VolumeFetch>,
    val services: List<Service>,
    val environments: List<Environment>,
    val secretStorages: List<SecretStorage>,
    val project: Project?,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(application: ApplicationEntity) : this(
        name = application.name,
        namespace = application.namespace,
        comment = application.comment,
        version = application.version,

        labels = application.labels.map { Label(it) },
        deployment = application.deployment?.let { DeploymentFetch(it) },
        volumes = application.volumes.map { VolumeFetch(it) },
        services = application.services.map { Service(it) },
        environments = application.environments.map { Environment(it) },
        secretStorages = application.secretStorages.map { SecretStorage(it) },
        project = application.project?.let { Project(it) },

        srl = application.srl,
        createdBy = application.createdBy,
        createdAt = application.createdAt,
        modifiedBy = application.modifiedBy,
        modifiedAt = application.modifiedAt
    )

}