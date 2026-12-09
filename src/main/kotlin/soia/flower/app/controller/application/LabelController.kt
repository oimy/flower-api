package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.LabelPayload
import soia.flower.app.controller.application.payloads.LabelSavePayload
import soia.flower.domain.service.application.LabelService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
class LabelController(private val labelService: LabelService) {

    @PostMapping("/{applicationSrl}/labels")
    @Audited
    @Operation(summary = "Create label", description = "Creates a new label for an application")
    fun save(
        @PathVariable applicationSrl: Long,
        @RequestBody label: LabelSavePayload,
    ) =
        labelService.save(
            applicationSrl = applicationSrl,
            locationType = label.locationType,
            field = label.field,
            value = label.value
        )

    @GetMapping("/{applicationSrl}/labels")
    @Operation(summary = "Get labels", description = "Returns all labels for an application")
    fun findAll(@PathVariable applicationSrl: Long): List<LabelPayload> =
        labelService.findAllByApplication(applicationSrl).map { LabelPayload(it) }

    @DeleteMapping("/{applicationSrl}/labels/{labelSrl}")
    @Audited
    @Operation(summary = "Delete label", description = "Deletes a label by its SRL")
    fun delete(
        @PathVariable applicationSrl: Long,
        @PathVariable labelSrl: Long,
    ) =
        labelService.delete(applicationSrl = applicationSrl, labelSrl = labelSrl)

}