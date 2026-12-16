package soia.flower.domain.service.vault.values

data class ApplicationCreationNames(
    val approle: String,
    val approleIdPolicy: String,
    val secretPath: String,
    val secretMetadataPolicy: String,
    val secretReaderPolicy: String,
    val secretWriterPolicy: String,
)
