package soia.flower.infra.database.dolphin.build

import org.springframework.data.jpa.repository.JpaRepository

interface ApplicationBuildJobRepository : JpaRepository<ApplicationBuildJobEntity, Long> {

    fun findAllByOrderByModifiedAtDesc(): List<ApplicationBuildJobEntity>

}