package soia.flower.domain.service.vault

import soia.flower.infra.asvault.models.auth.AsvaultApproleGenerateSecretIdResponse
import soia.flower.infra.asvault.models.auth.AsvaultApproleListResponse
import soia.flower.infra.asvault.models.auth.AsvaultApproleReadResponse
import soia.flower.infra.asvault.models.auth.AsvaultApproleReadRoleIdResponse

interface ApproleService {

    fun create(name: String)

    fun read(name: String): AsvaultApproleReadResponse

    fun list(): AsvaultApproleListResponse

    fun assignPolicy(name: String, policyName: String)

    fun removePolicy(name: String, policyName: String)

    fun delete(name: String)

    fun getRoleId(name: String): AsvaultApproleReadRoleIdResponse

    fun generateWrappedSecretId(name: String): AsvaultApproleGenerateSecretIdResponse

    fun login(roleId: String, secretId: String): String

    fun unwrapSecretId(wrappedSecretId: String): String

}