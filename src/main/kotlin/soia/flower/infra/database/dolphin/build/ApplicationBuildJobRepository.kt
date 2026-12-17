package soia.flower.infra.database.dolphin.build

import org.springframework.data.jpa.repository.JpaRepository
import soia.flower.infra.database.dolphin.build.enums.BuildStep

interface ApplicationBuildJobRepository : JpaRepository<ApplicationBuildJobEntity, Long> {

    fun findAllByOrderByModifiedAtDesc(): List<ApplicationBuildJobEntity>

    fun findAllByStep(step: BuildStep): List<ApplicationBuildJobEntity>

}