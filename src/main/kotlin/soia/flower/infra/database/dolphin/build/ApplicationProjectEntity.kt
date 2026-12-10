package soia.flower.infra.database.dolphin.build

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_project
 *
 * @property application (application)
 * @property name project name
 * @property owner project owner
 * @property branch git branch
 * @property dockerfilePath path to Dockerfile
 */
@Entity
@Table(name = "application_project")
class ApplicationProjectEntity(
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    var name: String,

    var owner: String,

    var branch: String,

    var dockerfilePath: String,
) :
    BaseEntity()
