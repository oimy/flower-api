package soia.flower.infra.database.dolphin.deploy

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import soia.flower.infra.database.dolphin.base.enums.JobStatus

interface ApplicationDeployJobRepository : JpaRepository<ApplicationDeployJobEntity, Long> {

    fun findAllByOrderByModifiedAtDesc(): List<ApplicationDeployJobEntity>

    fun findAllByStatus(status: JobStatus): List<ApplicationDeployJobEntity>

    @Query(
        """
        select job.srl
        from application_deploy_job job
        where true
          and job.status = 'PENDING'
        order by job.created_at
        limit 1
        for update skip locked 
    """, nativeQuery = true
    )
    fun findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked(): Long?

}