package soia.flower.infra.database.dolphin.application

import org.springframework.data.jpa.repository.JpaRepository

interface ApplicationSecretStorageRepository : JpaRepository<ApplicationSecretStorageEntity, Long> {

    fun findAllByApplication(application: ApplicationEntity): List<ApplicationSecretStorageEntity>

}
