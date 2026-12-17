package soia.flower.infra.database.dolphin.application

import org.springframework.data.jpa.repository.JpaRepository

interface ApplicationProjectRepository : JpaRepository<ApplicationProjectEntity, Long>
