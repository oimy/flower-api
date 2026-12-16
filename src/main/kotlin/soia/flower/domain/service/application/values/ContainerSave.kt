package soia.flower.domain.service.application.values

import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy

data class ContainerSave(
    val name: String,
    val image: String,
    val imagePullPolicy: ImagePullPolicy,
    val entrypoints: List<String>,
    val args: List<String>,
    val resourceMap: Map<String, Any>,
    val probeMap: Map<String, Any>,
    val etcMap: Map<String, Any>,
)