package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_environment
 *
 * @property application (application)
 * @property name name
 * @property label config key
 * @property value config value
 */
@Entity
@Table(name = "application_environment")
class ApplicationEnvironmentEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_srl", updatable = false, nullable = false)
    var application: ApplicationEntity,

    var name: String,

    var label: String,

    var value: String,
) : BaseEntity()
