package soia.flower.domain.service.application

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import soia.flower.domain.service.application.values.Label
import soia.flower.domain.service.application.values.LabelSave
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.application.ApplicationLabelEntity
import soia.flower.infra.database.dolphin.application.ApplicationLabelRepository
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.application.enums.LabelLocationType

@Service
class LabelServiceImpl(
    private val labelRepository: ApplicationLabelRepository,
    private val applicationRepository: ApplicationRepository,
) :
    LabelService {

    @Transactional
    override fun saveAll(applicationEntity: ApplicationEntity, labels: List<LabelSave>) {
        val labelEntities = labels.map { label ->
            ApplicationLabelEntity(
                application = applicationEntity,
                locationType = label.locationType,
                field = label.field,
                value = label.value
            )
        }
        labelRepository.saveAll(labelEntities)
    }

    @Transactional
    override fun save(applicationSrl: Long, locationType: LabelLocationType, field: String, value: String) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val labelEntity = ApplicationLabelEntity(
            application = applicationEntity,
            locationType = locationType,
            field = field,
            value = value
        )

        labelRepository.save(labelEntity)
    }

    @Transactional(readOnly = true)
    override fun findAllByApplication(applicationSrl: Long): List<Label> {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()

        return labelRepository.findAllByApplication(applicationEntity).map { Label(it) }
    }

    @Transactional
    override fun delete(applicationSrl: Long, labelSrl: Long) {
        val applicationEntity: ApplicationEntity = applicationRepository.findBySrlFetchEager(applicationSrl)
            ?: throw EntityNotFoundException()
        val labelEntity = applicationEntity.labels.find { it.srl == labelSrl }
            ?: throw EntityNotFoundException()

        applicationEntity.labels.remove(labelEntity)
    }

}
