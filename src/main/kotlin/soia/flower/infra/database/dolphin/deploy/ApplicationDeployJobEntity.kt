package soia.flower.infra.database.dolphin.deploy

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.base.JobEntity
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity
import soia.flower.infra.database.dolphin.deploy.enums.DeployStep
import java.time.LocalDateTime

@Entity
@Table(name = "application_deploy_job")
class ApplicationDeployJobEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "build_job_srl", updatable = false, nullable = false)
    var buildJob: ApplicationBuildJobEntity,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    @Enumerated(value = EnumType.STRING)
    var step: DeployStep = DeployStep.WAITING,

    var message: String? = null,

    var roleId: String,

    var secretId: String,

    var startedAt: LocalDateTime? = null,

    var endedAt: LocalDateTime? = null,
) :
    JobEntity()