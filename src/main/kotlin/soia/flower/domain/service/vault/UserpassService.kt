package soia.flower.domain.service.vault

import soia.flower.infra.asvault.models.auth.AsvaultUserpassListResponse

interface UserpassService {

    fun login(username: String, password: String): String

    fun list(): AsvaultUserpassListResponse

    fun assignPolicy(name: String, policyName: String)

    fun removePolicy(name: String, policyName: String)

}