package soia.flower.infra.database.dolphin.build

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.base.BaseEntity
import soia.flower.infra.database.dolphin.build.enums.SecretFormType

/**
 * # application_secret_storage
 *
 * @property application (application)
 * @property name secret name
 * @property sourcePath path to secret source
 * @property formType secret form type
 */
@Entity
@Table(name = "application_secret_storage")
class ApplicationSecretStorageEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    var name: String,

    var sourcePath: String,

    var formType: SecretFormType,
) :
    BaseEntity()
