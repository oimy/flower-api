package soia.flower.domain.service.vault

import soia.flower.infra.asvault.models.sys.AsvaultPolicyRecord

interface PolicyService {

    fun create(name: String, records: List<AsvaultPolicyRecord>)

    fun delete(name: String)

}