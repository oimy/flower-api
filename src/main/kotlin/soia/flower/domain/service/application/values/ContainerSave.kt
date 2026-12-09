package soia.flower.domain.service.application.values

data class ContainerSave(
    val name: String,
    val image: String,
    val entrypoints: List<String>,
    val args: List<String>,
    val resourceMap: Map<String, Any>,
    val probeMap: Map<String, Any>,
    val etcMap: Map<String, Any>,
)