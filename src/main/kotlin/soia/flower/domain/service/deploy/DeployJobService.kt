package soia.flower.domain.service.deploy

import soia.flower.domain.service.deploy.values.DeployJob
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.deploy.enums.DeployStep

interface DeployJobService {

    fun save(buildJobSrl: Long, applicationSrl: Long, roleId: String, secretId: String)

    fun pollPending(): DeployJob?

    fun findAllByOrderByModifiedAtDesc(): List<DeployJob>

    fun findAllByStatus(status: JobStatus): List<DeployJob>

    @Deprecated("")
    fun start(srl: Long)

    fun progress(srl: Long, step: DeployStep, message: String?)

    fun success(srl: Long)

    fun fail(srl: Long, reason: String)

}