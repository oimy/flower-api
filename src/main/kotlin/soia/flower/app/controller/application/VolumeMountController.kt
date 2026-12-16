package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.VolumeMountPayload
import soia.flower.app.controller.application.payloads.VolumeMountSavePayload
import soia.flower.domain.service.application.VolumeMountService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications/volume-mounts")
@Tag(name = "Application Volume", description = "Application volume management APIs")
class VolumeMountController(
    private val volumeMountService: VolumeMountService,
) {

    @PostMapping
    @Audited
    @Operation(summary = "Create volume mount", description = "Creates a new volume mount for an application")
    fun save(@RequestBody mount: VolumeMountSavePayload) {
        volumeMountService.save(
            containerSrl = mount.containerSrl,
            volumeSrl = mount.volumeSrl,
            path = mount.path,
            subPath = mount.subPath,
            readOnly = mount.readOnly,
        )
    }

    @GetMapping
    @Operation(summary = "Get volume mounts", description = "Gets all volume mounts for an application")
    fun findAllByVolume(@RequestParam volumeSrl: Long): List<VolumeMountPayload> =
        volumeMountService.findAllByVolume(volumeSrl).map { VolumeMountPayload(it) }

    @DeleteMapping
    @Audited
    @Operation(summary = "Delete volume mount", description = "Deletes a volume mount by its SRL")
    fun delete(@RequestParam volumeSrl: Long, @RequestParam mountSrl: Long) {
        volumeMountService.delete(volumeSrl, mountSrl)
    }

}
