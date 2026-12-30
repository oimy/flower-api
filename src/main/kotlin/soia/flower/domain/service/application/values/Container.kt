package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationContainerEntity
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy
import java.time.LocalDateTime
import java.util.*

data class Container(
    val deploymentSrl: Long,
    val name: String,
    val image: String,
    val imagePullPolicy: ImagePullPolicy,
    val initialized: Boolean,
    val entrypoints: MutableList<String>,
    val args: MutableList<String>,
    val resourceMap: MutableMap<String, Any>,
    val probeMap: MutableMap<String, Any>,
    val etcMap: MutableMap<String, Any>,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(container: ApplicationContainerEntity) : this(
        deploymentSrl = container.deployment.srl,
        name = container.name,
        image = container.image,
        imagePullPolicy = container.imagePullPolicy,
        initialized = container.initialized,
        entrypoints = container.entrypoints,
        args = container.args,
        resourceMap = container.resourceMap,
        probeMap = container.probeMap,
        etcMap = container.etcMap,

        srl = container.srl,
        createdBy = container.createdBy,
        createdAt = container.createdAt,
        modifiedBy = container.modifiedBy,
        modifiedAt = container.modifiedAt
    )

}