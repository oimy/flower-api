package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.application.enums.VolumeSourceType
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_volume
 *
 * @property application (application)
 * @property name name
 * @property sourceType source type
 * @property sourceName source name
 * @property sourceKey source key
 */
@Entity
@Table(name = "application_volume")
class ApplicationVolumeEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    var name: String,

    @Enumerated(value = EnumType.STRING)
    var sourceType: VolumeSourceType,

    var sourceName: String,

    var sourceKey: String,
) :
    BaseEntity() {

    @OneToMany(mappedBy = "volume", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val mounts: MutableList<ApplicationVolumeMountEntity> = mutableListOf()

}
