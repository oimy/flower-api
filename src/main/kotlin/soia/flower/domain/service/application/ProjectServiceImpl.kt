package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.Project
import soia.flower.domain.service.application.values.ProjectSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.application.ApplicationProjectEntity
import soia.flower.infra.database.dolphin.application.ApplicationProjectRepository

@Service
class ProjectServiceImpl(
    private val projectRepository: ApplicationProjectRepository,
    private val applicationRepository: ApplicationRepository,
) :
    ProjectService {

    @Transactional
    override fun save(applicationEntity: ApplicationEntity, project: ProjectSave) {
        val projectEntity = ApplicationProjectEntity(
            application = applicationEntity,
            name = project.name,
            owner = project.owner,
            branch = project.branch,
            dockerfilePath = project.dockerfilePath
        )

        projectRepository.save(projectEntity)
    }

    @Transactional(readOnly = true)
    override fun findByApplication(applicationSrl: Long): Project =
        applicationRepository.findBySrlFetchEager(applicationSrl)
            ?.project?.let { Project(it) }
            ?: throw EntityNotFoundException()

    @Transactional
    override fun modify(
        applicationSrl: Long,
        projectSrl: Long,
        name: String,
        branch: String,
        dockerfilePath: String,
    ) {
        val applicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        require(applicationEntity.project?.srl == projectSrl) { "Project not found or not belong to this application" }
        val projectEntity = applicationEntity.project
            ?: throw EntityNotFoundException()

        projectEntity.name = name
        projectEntity.branch = branch
        projectEntity.dockerfilePath = dockerfilePath
    }

}