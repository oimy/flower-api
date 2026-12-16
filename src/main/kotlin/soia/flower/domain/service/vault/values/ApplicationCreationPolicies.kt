package soia.flower.domain.service.vault.values

import soia.flower.infra.asvault.models.sys.AsvaultPolicyRecord

data class ApplicationCreationPolicies(
    val secretMetadata: List<AsvaultPolicyRecord>,
    val secretReader: List<AsvaultPolicyRecord>,
    val secretWriter: List<AsvaultPolicyRecord>,
    val approleId: List<AsvaultPolicyRecord>,
)
