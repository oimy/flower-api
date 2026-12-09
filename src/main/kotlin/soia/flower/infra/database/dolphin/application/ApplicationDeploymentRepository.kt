package soia.flower.infra.database.dolphin.application

import org.springframework.data.jpa.repository.JpaRepository

interface ApplicationDeploymentRepository : JpaRepository<ApplicationDeploymentEntity, Long> {
    fun findByApplication(application: ApplicationEntity): ApplicationDeploymentEntity?
}
