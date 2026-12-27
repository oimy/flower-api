package soia.flower.infra.database.dolphin.build

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import soia.flower.infra.database.dolphin.base.enums.JobStatus

interface ApplicationBuildJobRepository : JpaRepository<ApplicationBuildJobEntity, Long> {

    fun findAllByOrderByModifiedAtDesc(): List<ApplicationBuildJobEntity>

    fun findAllByStatus(status: JobStatus): List<ApplicationBuildJobEntity>

    @Query("""
        select job.srl
        from application_build_job job
        where true
          and job.status = 'PENDING'
        order by job.created_at
        limit 1
        for update skip locked 
    """, nativeQuery = true)
    fun findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked(): Long?

}