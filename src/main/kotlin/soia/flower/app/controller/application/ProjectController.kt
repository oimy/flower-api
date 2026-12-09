package soia.flower.app.controller.application

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*
import soia.flower.app.controller.application.payloads.ProjectModifyPayload
import soia.flower.app.controller.application.payloads.ProjectPayload
import soia.flower.domain.service.application.ProjectService
import soia.flower.infra.database.auditor.annotations.Audited

@RestController
@RequestMapping("/applications")
@Tag(name = "Application Project", description = "Application project management APIs")
class ProjectController(
    private val projectService: ProjectService,
) {

    @PatchMapping("/{applicationSrl}/projects/{projectSrl}")
    @Audited
    @Operation(summary = "Update project", description = "Updates project settings for an application")
    fun modify(
        @PathVariable applicationSrl: Long,
        @PathVariable projectSrl: Long,
        @RequestBody project: ProjectModifyPayload,
    ) {
        projectService.modify(
            applicationSrl = applicationSrl,
            projectSrl = projectSrl,
            name = project.name,
            branch = project.branch,
            dockerfilePath = project.dockerfilePath
        )
    }

    @GetMapping("/{applicationSrl}/projects")
    @Audited
    @Operation(summary = "Get projects", description = "Returns all projects for an application")
    fun findByApplication(@PathVariable applicationSrl: Long): ProjectPayload =
        ProjectPayload(projectService.findByApplication(applicationSrl))

}
