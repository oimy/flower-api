package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.Label
import soia.flower.domain.service.application.values.LabelSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.enums.LabelLocationType

interface LabelService {

    fun saveAll(applicationEntity: ApplicationEntity, labels: List<LabelSave>)

    fun save(applicationSrl: Long, locationType: LabelLocationType, field: String, value: String)

    fun findAllByApplication(applicationSrl: Long): List<Label>

    fun delete(applicationSrl: Long, labelSrl: Long)

}
