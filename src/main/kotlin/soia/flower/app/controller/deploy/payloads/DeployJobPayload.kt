package soia.flower.app.controller.deploy.payloads

import soia.flower.domain.service.deploy.values.DeployJob
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.deploy.enums.DeployStep

data class DeployJobPayload(
    val srl: Long,
    val buildJobSrl: Long,
    val applicationSrl: Long,
    val status: JobStatus,
    val reason: String?,
    val step: DeployStep,
    val message: String?,
    val roleId: String,
    val secretId: String,
) {

    constructor(job: DeployJob) : this(
        srl = job.srl,
        buildJobSrl = job.buildJobSrl,
        applicationSrl = job.applicationSrl,
        status = job.status,
        reason = job.reason,
        step = job.step,
        message = job.message,
        roleId = job.roleId,
        secretId = job.secretId,
    )

}