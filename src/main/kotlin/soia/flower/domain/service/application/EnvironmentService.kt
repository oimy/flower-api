package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.Environment
import soia.flower.domain.service.application.values.EnvironmentSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity

interface EnvironmentService {

    fun saveAll(applicationEntity: ApplicationEntity, environments: List<EnvironmentSave>)

    fun save(applicationSrl: Long, name: String, label: String, value: String)

    fun findAllByApplication(applicationSrl: Long): List<Environment>

    fun delete(applicationSrl: Long, environmentSrl: Long)

}
