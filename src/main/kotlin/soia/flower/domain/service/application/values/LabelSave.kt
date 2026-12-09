package soia.flower.domain.service.application.values

import soia.flower.infra.database.dolphin.application.enums.LabelLocationType

data class LabelSave(
    val locationType: LabelLocationType,
    val field: String,
    val value: String,
) {

    companion object {
        fun ofDeployment(field: String, value: String) = LabelSave(
            locationType = LabelLocationType.DEPLOYMENT,
            field = field,
            value = value,
        )

        fun ofSelector(field: String, value: String) = LabelSave(
            locationType = LabelLocationType.SELECTOR,
            field = field,
            value = value,
        )

        fun ofTemplate(field: String, value: String) = LabelSave(
            locationType = LabelLocationType.TEMPLATE,
            field = field,
            value = value,
        )

        fun ofService(field: String, value: String) = LabelSave(
            locationType = LabelLocationType.SERVICE,
            field = field,
            value = value,
        )
    }

}