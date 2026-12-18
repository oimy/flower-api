package soia.flower.infra.database.dolphin.deploy

import org.springframework.data.jpa.repository.JpaRepository
import soia.flower.infra.database.dolphin.base.enums.JobStatus

interface ApplicationDeployJobRepository : JpaRepository<ApplicationDeployJobEntity, Long> {

    fun findAllByOrderByModifiedAtDesc(): List<ApplicationDeployJobEntity>

    fun findAllByStatus(status: JobStatus): List<ApplicationDeployJobEntity>

}