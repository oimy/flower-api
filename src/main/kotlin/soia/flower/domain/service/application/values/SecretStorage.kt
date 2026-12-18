package soia.flower.domain.service.application.values

import soia.flower.domain.service.base.BaseValue
import soia.flower.infra.database.dolphin.application.ApplicationSecretStorageEntity
import soia.flower.infra.database.dolphin.application.enums.SecretFormType
import java.time.LocalDateTime
import java.util.*

data class SecretStorage(
    val applicationSrl: Long,
    val name: String,
    val path: String,
    val fileName: String,
    val formType: SecretFormType,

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
        path = secretStorage.path,
        fileName = secretStorage.fileName,
        formType = secretStorage.formType,

        srl = secretStorage.srl,
        createdBy = secretStorage.createdBy,
        createdAt = secretStorage.createdAt,
        modifiedBy = secretStorage.modifiedBy,
        modifiedAt = secretStorage.modifiedAt
    )

}
