package soia.flower.app.controller.application.payloads

import soia.flower.domain.service.application.values.Project

data class ProjectPayload(
    val srl: Long,
    val name: String,
    val owner: String,
    val branch: String,
    val dockerfilePath: String,
) {

    constructor(project: Project) : this(
        srl = project.srl,
        name = project.name,
        owner = project.owner,
        branch = project.branch,
        dockerfilePath = project.dockerfilePath,
    )

}