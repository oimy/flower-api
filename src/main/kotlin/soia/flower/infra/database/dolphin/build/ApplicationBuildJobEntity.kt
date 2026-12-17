package soia.flower.infra.database.dolphin.build

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.base.JobEntity
import soia.flower.infra.database.dolphin.build.enums.BuildStep
import java.time.LocalDateTime

/**
 * # application_build_job
 *
 * @property application (application)
 * @property imageTag docker image tag
 * @property step current build step
 * @property message build message
 * @property startedAt build start time
 * @property endedAt build end time
 */
@Entity
@Table(name = "application_build_job")
class ApplicationBuildJobEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    var imageTag: String,

    @Enumerated(value = EnumType.STRING)
    var step: BuildStep = BuildStep.DOWNLOAD,

    var message: String? = null,

    var startedAt: LocalDateTime = LocalDateTime.now(),

    var endedAt: LocalDateTime? = null,
) :
    JobEntity()