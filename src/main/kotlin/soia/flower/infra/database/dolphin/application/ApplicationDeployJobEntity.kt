package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.base.JobEntity
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity

/**
 * # application_deploy_job
 *
 * @property buildJob (application_build_job)
 * @property application (application)
 * @property step step
 * @property message message
 */
@Entity
@Table(name = "application_deploy_job")
class ApplicationDeployJobEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "build_srl", updatable = false, nullable = false)
    var buildJob: ApplicationBuildJobEntity,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_srl", updatable = false, nullable = false)
    var application: ApplicationEntity,

    var step: String,

    var message: String,
) :
    JobEntity()
