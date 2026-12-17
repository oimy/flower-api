package soia.flower.app.controller.build

import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.build.payloads.BuildJobEndPayload
import soia.flower.app.controller.build.payloads.BuildJobPayload
import soia.flower.app.controller.build.payloads.BuildJobProgressPayload
import soia.flower.app.controller.build.payloads.BuildJobSavePayload
import soia.flower.domain.service.build.BuildJobService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/build/jobs")
class BuildJobController(
    private val buildJobService: BuildJobService,
) {

    @PostMapping
    @Audited
    fun save(@RequestBody payload: BuildJobSavePayload) =
        BuildJobPayload(job = buildJobService.save(payload.applicationSrl, payload.imageTag))

    @GetMapping
    fun findAll(): List<BuildJobPayload> =
        buildJobService.findAllByOrderByModifiedAtDesc().map { BuildJobPayload(it) }

    @GetMapping("/pending")
    fun getPendingJobs(): List<BuildJobPayload> =
        buildJobService.getPendingJobs().map { BuildJobPayload(it) }

    @PatchMapping("/{srl}/download")
    @Audited
    fun download(@PathVariable srl: Long) =
        buildJobService.download(srl = srl)

    @PatchMapping("/{srl}/progress")
    @Audited
    fun progress(@PathVariable srl: Long, @RequestBody payload: BuildJobProgressPayload) =
        buildJobService.progress(srl = srl, step = payload.step, message = payload.message)

    @PatchMapping("/{srl}/done")
    @Audited
    fun done(@PathVariable srl: Long, @RequestBody payload: BuildJobEndPayload) =
        buildJobService.done(srl = srl, message = payload.message)

    @PatchMapping("/{srl}/error")
    @Audited
    fun error(@PathVariable srl: Long, @RequestBody payload: BuildJobEndPayload) =
        buildJobService.error(srl = srl, message = payload.message)

}
