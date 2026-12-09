package soia.flower.infra.database.dolphin.application

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ApplicationVolumeRepository : JpaRepository<ApplicationVolumeEntity, Long>