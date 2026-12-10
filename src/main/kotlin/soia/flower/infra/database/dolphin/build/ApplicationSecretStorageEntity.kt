package soia.flower.infra.database.dolphin.build

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_secret_storage
 *
 * @property application (application)
 * @property name secret name
 * @property sourcePath path to secret source
 * @property mountPath path to mount secret
 */
@Entity
@Table(name = "application_secret_storage")
class ApplicationSecretStorageEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    var name: String,

    var sourcePath: String,

    var mountPath: String,
) :
    BaseEntity()
