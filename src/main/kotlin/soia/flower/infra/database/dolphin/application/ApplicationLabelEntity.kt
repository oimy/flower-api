package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import org.springframework.dao.DataIntegrityViolationException
import soia.flower.infra.database.dolphin.application.enums.LabelLocationType
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_label
 *
 * @property application (application)
 * @property field label field
 * @property value label value
 * @throws DataIntegrityViolationException if the combination of application and field already exists
 */
@Entity
@Table(name = "application_label")
class ApplicationLabelEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(updatable = false, nullable = false)
    var application: ApplicationEntity,

    @Enumerated(value = EnumType.STRING)
    var locationType: LabelLocationType,

    var field: String,

    var value: String,
) :
    BaseEntity()
