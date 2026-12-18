package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.VolumePayload
import soia.flower.app.controller.application.payloads.VolumeSavePayload
import soia.flower.domain.service.application.VolumeService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
@Tag(name = "Application Volume", description = "Application volume management APIs")
class VolumeController(
    private val volumeService: VolumeService,
) {

    @PostMapping("/{applicationSrl}/volumes")
    @Audited
    @Operation(summary = "Update volumes", description = "Updates all volumes for an application")
    fun save(@PathVariable applicationSrl: Long, @RequestBody volume: VolumeSavePayload) {
        volumeService.save(
            applicationSrl,
            name = volume.name,
            sourceType = volume.sourceType,
            sourceName = volume.sourceName,
            sourceKey = volume.sourceKey
        )
    }

    @GetMapping("/{applicationSrl}/volumes")
    @Audited
    @Operation(summary = "Get volumes", description = "Gets all volumes for an application")
    fun findAllByApplication(@PathVariable applicationSrl: Long): List<VolumePayload> =
        volumeService.findAllByApplication(applicationSrl).map { VolumePayload(it) }

    @DeleteMapping("/{applicationSrl}/volumes/{volumeSrl}")
    @Audited
    @Operation(summary = "Delete volumes", description = "Deletes all volumes for an application")
    fun delete(@PathVariable applicationSrl: Long, @PathVariable volumeSrl: Long) {
        volumeService.delete(applicationSrl = applicationSrl, volumeSrl = volumeSrl)
    }

}
