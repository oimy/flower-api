package soia.flower.app.controller.build

import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.build.payloads.BuildJobFailPayload
import soia.flower.app.controller.build.payloads.BuildJobPayload
import soia.flower.app.controller.build.payloads.BuildJobProgressPayload
import soia.flower.app.controller.build.payloads.BuildJobSavePayload
import soia.flower.domain.service.airflow.AirflowService
import soia.flower.domain.service.build.BuildJobService
import soia.flower.domain.service.build.BuildService
import soia.flower.infra.database.auditor.annotations.Audited
import soia.flower.infra.database.dolphin.base.enums.JobStatus

@RestController
@RequestMapping("/build/jobs")
class BuildJobController(
    private val buildJobService: BuildJobService,
    private val buildService: BuildService,
    private val airflowService: AirflowService,
) {

    companion object {
        private const val BUILD_DAG_ID = "build_application_v1"
    }

    @PostMapping
    @Audited
    fun save(@RequestBody payload: BuildJobSavePayload): BuildJobPayload {
        val savedJob = buildService.save(payload.applicationSrl, payload.imageTag)
        airflowService.triggerDag(dagId = BUILD_DAG_ID)
        return BuildJobPayload(savedJob)
    }

    @GetMapping
    fun findAll(): List<BuildJobPayload> =
        buildJobService.findAllByOrderByModifiedAtDesc().map { BuildJobPayload(it) }

    @GetMapping("/{srl}")
    fun findBySrl(@PathVariable srl: Long): BuildJobPayload =
        BuildJobPayload(job = buildJobService.findBySrl(srl))

    @GetMapping("/poll/pending")
    fun pollPending(): BuildJobPayload? =
        buildJobService.pollPending()?.let { BuildJobPayload(it) }

    @GetMapping("/pending")
    fun getPendingJobs(): List<BuildJobPayload> =
        buildJobService.findAllByStatus(status = JobStatus.PENDING).map { BuildJobPayload(it) }

    @GetMapping("/progress")
    fun getProgressJobs(): List<BuildJobPayload> =
        buildJobService.findAllByStatus(status = JobStatus.PROGRESS).map { BuildJobPayload(it) }

    @PatchMapping("/{srl}/start")
    @Audited
    fun start(@PathVariable srl: Long) =
        buildJobService.start(srl = srl)

    @PatchMapping("/{srl}/progress")
    @Audited
    fun progress(@PathVariable srl: Long, @RequestBody payload: BuildJobProgressPayload) =
        buildJobService.progress(srl = srl, step = payload.step, message = payload.message)

    @PatchMapping("/{srl}/success")
    @Audited
    fun done(@PathVariable srl: Long) =
        buildJobService.success(srl = srl)

    @PatchMapping("/{srl}/fail")
    @Audited
    fun fail(@PathVariable srl: Long, @RequestBody payload: BuildJobFailPayload) =
        buildJobService.fail(srl = srl, reason = payload.reason)

}
