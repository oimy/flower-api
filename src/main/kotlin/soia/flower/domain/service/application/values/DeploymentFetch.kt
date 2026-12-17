package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationDeploymentEntity
import java.time.LocalDateTime
import java.util.*

data class DeploymentFetch(
    val replicas: Int,
    val terminationGracePeriodSeconds: Int,
    val etcMap: Map<String, Any>,

    val containers: List<Container>,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(deployment: ApplicationDeploymentEntity) : this(
        replicas = deployment.replicas,
        terminationGracePeriodSeconds = deployment.terminationGracePeriodSeconds,
        etcMap = deployment.etcMap,

        containers = deployment.containers.map { Container(it) },

        srl = deployment.srl,
        createdBy = deployment.createdBy,
        createdAt = deployment.createdAt,
        modifiedBy = deployment.modifiedBy,
        modifiedAt = deployment.modifiedAt
    )

}