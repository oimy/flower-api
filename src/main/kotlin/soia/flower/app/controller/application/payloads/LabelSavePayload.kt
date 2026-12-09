package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.LabelSave
import soia.flower.infra.database.dolphin.application.enums.LabelLocationType

data class LabelSavePayload(
    @field:Schema(description = "Label location type", example = "DEPLOYMENT")
    val locationType: LabelLocationType,
    @field:Schema(description = "Label field (key)", example = "app.kubernetes.io/name")
    val field: String,
    @field:Schema(description = "Label value", example = "flower-api")
    val value: String,
) {
    fun toValue() = LabelSave(
        locationType = locationType,
        field = field,
        value = value,
    )
}
