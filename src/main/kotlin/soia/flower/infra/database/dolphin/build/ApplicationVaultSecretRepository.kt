package soia.flower.infra.database.dolphin.build

import org.springframework.data.jpa.repository.JpaRepository

interface ApplicationVaultSecretRepository : JpaRepository<ApplicationSecretStorageEntity, Long>
