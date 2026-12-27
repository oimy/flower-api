package soia.flower.app.controller.deploy

import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.deploy.payloads.DeployJobFailPayload
import soia.flower.app.controller.deploy.payloads.DeployJobPayload
import soia.flower.app.controller.deploy.payloads.DeployJobProgressPayload
import soia.flower.app.controller.deploy.payloads.DeployJobSavePayload
import soia.flower.domain.service.deploy.DeployJobService
import soia.flower.domain.service.deploy.DeployService
import soia.flower.infra.database.auditor.annotations.Audited
import soia.flower.infra.database.dolphin.base.enums.JobStatus

@RestController
@RequestMapping("/deploy/jobs")
class DeployJobController(
    private val deployJobService: DeployJobService,
    private val deployService: DeployService,
) {

    @PostMapping
    @Audited
    fun create(@RequestBody job: DeployJobSavePayload) {
        deployService.create(
            buildJobSrl = job.buildJobSrl,
            applicationSrl = job.applicationSrl,
            roleId = job.roleId,
            secretId = job.secretId
        )
    }

    @GetMapping("/poll/pending")
    fun pollPending(): DeployJobPayload? =
        deployJobService.pollPending()?.let { DeployJobPayload(it) }

    @GetMapping("/pending")
    fun getPendingJobs(): List<DeployJobPayload> =
        deployJobService.findAllByStatus(status = JobStatus.PENDING).map { DeployJobPayload(it) }

    @GetMapping("/progress")
    fun getProgressJobs(): List<DeployJobPayload> =
        deployJobService.findAllByStatus(status = JobStatus.PROGRESS).map { DeployJobPayload(it) }

    @GetMapping
    fun findAll(): List<DeployJobPayload> =
        deployJobService.findAllByOrderByModifiedAtDesc().map { DeployJobPayload(it) }

    @PatchMapping("/{srl}/start")
    @Audited
    fun start(
        @PathVariable srl: Long,
    ) {
        deployJobService.start(srl)
    }

    @PatchMapping("/{srl}/progress")
    @Audited
    fun progress(
        @PathVariable srl: Long,
        @RequestBody payload: DeployJobProgressPayload,
    ) {
        deployJobService.progress(srl, payload.step, payload.message)
    }

    @PatchMapping("/{srl}/success")
    @Audited
    fun success(
        @PathVariable srl: Long,
    ) {
        deployJobService.success(srl)
    }

    @PatchMapping("/{srl}/fail")
    @Audited
    fun fail(
        @PathVariable srl: Long,
        @RequestBody payload: DeployJobFailPayload,
    ) {
        deployJobService.fail(srl = srl, reason = payload.reason)
    }

}