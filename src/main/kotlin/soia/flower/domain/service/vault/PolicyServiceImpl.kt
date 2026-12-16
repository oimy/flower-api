package soia.flower.domain.service.vault

import org.springframework.stereotype.Service
import soia.flower.infra.asvault.AsvaultClient
import soia.flower.infra.asvault.models.sys.AsvaultPolicyRecord

@Service
class PolicyServiceImpl(
    private val asvaultClient: AsvaultClient,
    private val tokenService: TokenService,
) :
    PolicyService {

    override fun create(name: String, records: List<AsvaultPolicyRecord>) =
        asvaultClient.policy
            .upsert(name = name, records = records, token = tokenService.getOrThrows())
            .execute()


    override fun delete(name: String) =
        asvaultClient.policy
            .delete(name = name, token = tokenService.getOrThrows())
            .execute()

}