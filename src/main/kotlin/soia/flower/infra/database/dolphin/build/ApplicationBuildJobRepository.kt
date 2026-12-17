package soia.flower.infra.database.dolphin.build

import org.springframework.data.jpa.repository.JpaRepository
import soia.flower.infra.database.dolphin.base.enums.JobStatus

interface ApplicationBuildJobRepository : JpaRepository<ApplicationBuildJobEntity, Long> {

    fun findAllByOrderByModifiedAtDesc(): List<ApplicationBuildJobEntity>

    fun findAllByStatus(status: JobStatus): List<ApplicationBuildJobEntity>

}