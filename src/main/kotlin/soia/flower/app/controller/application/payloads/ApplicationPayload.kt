package soia.flower.app.controller.application.payloads

import soia.flower.domain.service.application.values.Application

data class ApplicationPayload(
    val name: String,
    val namespace: String,
    val comment: String,
    val version: String,
    val deployment: DeploymentPayload?,
    val project: ProjectPayload?,
    val srl: Long,
) {

    constructor(application: Application) : this(
        name = application.name,
        namespace = application.namespace,
        comment = application.comment,
        version = application.version,
        deployment = application.deployment?.let { DeploymentPayload(it) },
        project = application.project?.let { ProjectPayload(it) },
        srl = application.srl,
    )

}