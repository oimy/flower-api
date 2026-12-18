package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.base.BaseEntity
import soia.flower.infra.database.dolphin.application.enums.SecretFormType

/**
 * # application_secret_storage
 *
 * @property application (application)
 * @property name secret name
 * @property path path to secret source
 * @property formType secret form type
 */
@Entity
@Table(name = "application_secret_storage")
class ApplicationSecretStorageEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    var name: String,

    var path: String,

    var fileName: String,

    @Enumerated(value = EnumType.STRING)
    var formType: SecretFormType,
) :
    BaseEntity()
