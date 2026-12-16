package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_volume_mount
 *
 * @property container (application_container)
 * @property volume (application_volume)
 * @property path mount path
 */
@Entity
@Table(name = "application_volume_mount")
class ApplicationVolumeMountEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "container_srl", updatable = false, nullable = false)
    var container: ApplicationContainerEntity,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "volume_srl", updatable = false, nullable = false)
    var volume: ApplicationVolumeEntity,

    var path: String,

    var subPath: String?,

    var readOnly: Boolean,
) :
    BaseEntity()
