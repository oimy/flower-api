package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.build.ApplicationSecretStorageEntity
import java.time.LocalDateTime
import java.util.*

data class SecretStorage(
    val applicationSrl: Long,
    val name: String,
    val sourcePath: String,
    val mountPath: String,

    override val srl: Long,
    override val createdBy: UUID,
    override val createdAt: LocalDateTime,
    override val modifiedBy: UUID,
    override val modifiedAt: LocalDateTime,
) :
    BaseValue {

    constructor(secretStorage: ApplicationSecretStorageEntity) : this(
        applicationSrl = secretStorage.application.srl,
        name = secretStorage.name,
        sourcePath = secretStorage.sourcePath,
        mountPath = secretStorage.mountPath,

        srl = secretStorage.srl,
        createdBy = secretStorage.createdBy,
        createdAt = secretStorage.createdAt,
        modifiedBy = secretStorage.modifiedBy,
        modifiedAt = secretStorage.modifiedAt
    )

}
