package soia.flower.domain.service.vault

import soia.flower.domain.service.vault.values.ApplicationCreationNames
import soia.flower.domain.service.vault.values.ApplicationCreationPolicies
import soia.flower.infra.asvault.models.sys.AsvaultPolicyCapability
import soia.flower.infra.asvault.models.sys.AsvaultPolicyRecord

class ApplicationHelper {

    companion object {
        fun getCreationNames(applicationName: String) =
            ApplicationCreationNames(
                approle = "$applicationName-app",
                approleIdPolicy = "approle-id-$applicationName",
                secretPath = "/$applicationName/production",
                secretMetadataPolicy = "secret-metadata-$applicationName",
                secretReaderPolicy = "secret-reader-$applicationName",
                secretWriterPolicy = "secret-writer-$applicationName",
            )

        fun getCreationPolicies(applicationName: String, secretPath: String) =
            ApplicationCreationPolicies(
                approleId = createApproleIdPolicyRecords(approleName = "$applicationName-app"),
                secretMetadata = createSecretMetadataPolicyRecords(name = applicationName),
                secretReader = createSecretReaderPolicyRecords(secretPath = secretPath),
                secretWriter = createSecretWriterPolicyRecords(secretPath = secretPath),
            )

        private fun createSecretMetadataPolicyRecords(name: String): List<AsvaultPolicyRecord> =
            listOf(
                AsvaultPolicyRecord(
                    path = "secret/metadata/$name",
                    capabilities = listOf(AsvaultPolicyCapability.LIST)
                ),
                AsvaultPolicyRecord(
                    path = "secret/metadata/$name/*",
                    capabilities = listOf(AsvaultPolicyCapability.LIST, AsvaultPolicyCapability.READ)
                ),
            )

        private fun createSecretReaderPolicyRecords(secretPath: String): List<AsvaultPolicyRecord> =
            listOf(
                AsvaultPolicyRecord(
                    path = "secret/data$secretPath",
                    capabilities = listOf(AsvaultPolicyCapability.READ)
                ),
                AsvaultPolicyRecord(
                    path = "secret/data$secretPath/*",
                    capabilities = listOf(AsvaultPolicyCapability.READ)
                ),
            )

        private fun createSecretWriterPolicyRecords(secretPath: String): List<AsvaultPolicyRecord> =
            listOf(
                AsvaultPolicyRecord(
                    path = "secret/data$secretPath",
                    capabilities = listOf(AsvaultPolicyCapability.CREATE, AsvaultPolicyCapability.UPDATE)
                ),
                AsvaultPolicyRecord(
                    path = "secret/data$secretPath/*",
                    capabilities = listOf(AsvaultPolicyCapability.CREATE, AsvaultPolicyCapability.UPDATE)
                )
            )

        private fun createApproleIdPolicyRecords(approleName: String): List<AsvaultPolicyRecord> =
            listOf(
                AsvaultPolicyRecord(
                    path = "auth/approle/role/$approleName/role-id",
                    capabilities = listOf(AsvaultPolicyCapability.READ)
                ),
                AsvaultPolicyRecord(
                    path = "auth/approle/role/$approleName/secret-id",
                    capabilities = listOf(AsvaultPolicyCapability.CREATE, AsvaultPolicyCapability.UPDATE),
                    options = mapOf("min_wrapping_ttl" to "60s", "max_wrapping_ttl" to "600s")
                )
            )
    }

}