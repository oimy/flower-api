package soia.flower.infra.database.dolphin.application

import org.springframework.data.jpa.repository.JpaRepository

interface ApplicationLabelRepository : JpaRepository<ApplicationLabelEntity, Long> {

    fun findAllByApplication(application: ApplicationEntity): List<ApplicationLabelEntity>

}
