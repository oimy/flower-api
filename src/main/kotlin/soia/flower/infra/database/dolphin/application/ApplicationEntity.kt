package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import org.springframework.dao.DataIntegrityViolationException
import soia.flower.infra.database.dolphin.base.BaseEntity
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity
import soia.flower.infra.database.dolphin.build.ApplicationProjectEntity
import soia.flower.infra.database.dolphin.build.ApplicationSecretStorageEntity

/**
 * # application
 *
 * @property name application name
 * @property namespace application namespace
 * @property comment application comment
 * @throws DataIntegrityViolationException if the combination of name and namespace already exists
 */
@Entity
@Table(name = "application")
class ApplicationEntity(
    var name: String,

    var namespace: String,

    var comment: String,

    var version: String,
) :
    BaseEntity() {

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val labels: MutableList<ApplicationLabelEntity> = mutableListOf()

    @OneToOne(mappedBy = "application", cascade = [CascadeType.ALL], orphanRemoval = true)
    var deployment: ApplicationDeploymentEntity? = null

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    var volumes: MutableList<ApplicationVolumeEntity> = mutableListOf()

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val services: MutableList<ApplicationServiceEntity> = mutableListOf()

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val environments: MutableList<ApplicationEnvironmentEntity> = mutableListOf()

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val secretStorages: MutableList<ApplicationSecretStorageEntity> = mutableListOf()

    @OneToOne(mappedBy = "application", cascade = [CascadeType.ALL], orphanRemoval = true)
    val project: ApplicationProjectEntity? = null

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val buildJobs: MutableList<ApplicationBuildJobEntity> = mutableListOf()

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val deployJobs: MutableList<ApplicationDeployJobEntity> = mutableListOf()

}