package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import soia.flower.domain.service.application.values.Label
import soia.flower.infra.database.dolphin.application.enums.LabelLocationType

@Schema(description = "Label information")
data class LabelPayload(
    val srl: Long,
    val locationType: LabelLocationType,
    val field: String,
    val value: String,
) {
    constructor(label: Label) : this(
        srl = label.srl,
        locationType = label.locationType,
        field = label.field,
        value = label.value
    )
}
