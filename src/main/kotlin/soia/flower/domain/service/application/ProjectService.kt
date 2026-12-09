package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.Project
import soia.flower.domain.service.application.values.ProjectSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity

interface ProjectService {

    fun save(applicationEntity: ApplicationEntity, project: ProjectSave)

    fun findByApplication(applicationSrl: Long): Project

    fun modify(applicationSrl: Long, projectSrl: Long, name: String, branch: String, dockerfilePath: String)

}