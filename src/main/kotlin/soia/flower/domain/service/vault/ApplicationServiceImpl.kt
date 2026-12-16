package soia.flower.domain.service.vault

import org.springframework.stereotype.Service
import soia.flower.domain.service.vault.values.ApplicationCreationNames
import soia.flower.domain.service.vault.values.ApplicationCreationPolicies

@Service("VaultApplicationService")
class ApplicationServiceImpl(
    private val approleService: ApproleService,
    private val secretService: SecretService,
    private val policyService: PolicyService,
    private val userpassService: UserpassService,
) :
    ApplicationService {

    override fun create(name: String, usernames: List<String>) {
        val names: ApplicationCreationNames = ApplicationHelper.getCreationNames(
            applicationName = name
        )
        val policies: ApplicationCreationPolicies = ApplicationHelper.getCreationPolicies(
            applicationName = name,
            secretPath = names.secretPath,
        )

        ApplicationSaga()
            .register(
                action = { approleService.create(name = names.approle) },
                rollback = { approleService.delete(name = names.approle) }
            )
            .register(
                action = { secretService.create(path = names.secretPath, data = mapOf("hello" to name)) },
                rollback = { secretService.delete(path = names.secretPath) }
            )
            .register(
                action = { policyService.create(name = names.secretMetadataPolicy, records = policies.secretMetadata) },
                rollback = { policyService.delete(name = names.secretMetadataPolicy) }
            )
            .register(
                action = { policyService.create(name = names.secretReaderPolicy, records = policies.secretReader) },
                rollback = { policyService.delete(name = names.secretReaderPolicy) }
            )
            .register(
                action = { policyService.create(name = names.secretWriterPolicy, records = policies.secretWriter) },
                rollback = { policyService.delete(name = names.secretWriterPolicy) }
            )
            .register(
                action = { policyService.create(name = names.approleIdPolicy, records = policies.approleId) },
                rollback = { policyService.delete(name = names.approleIdPolicy) }
            )
            .register(
                action = { approleService.assignPolicy(name = names.approle, policyName = names.secretReaderPolicy) },
                rollback = { approleService.removePolicy(name = names.approle, policyName = names.secretReaderPolicy) }
            )
            .apply {
                usernames.forEach { username ->
                    listOf(
                        names.secretMetadataPolicy,
                        names.secretReaderPolicy,
                        names.secretWriterPolicy,
                        names.approleIdPolicy,
                    )
                        .forEach { policyName ->
                            register(
                                action = {
                                    userpassService.assignPolicy(name = username, policyName = policyName)
                                },
                                rollback = {
                                    userpassService.removePolicy(name = username, policyName = policyName)
                                }
                            )
                        }
                }
            }
            .execute()
    }

    override fun list(): List<String> = approleService.list()
        .data.keys
        .map { it.replace("-app", "") }

    override fun delete(name: String) {
        val names: ApplicationCreationNames = ApplicationHelper.getCreationNames(name)

        this.deleteByNames(creationNames = names)
    }

    private fun deleteByNames(creationNames: ApplicationCreationNames) {
        listOf(
            { approleService.delete(name = creationNames.approle) },
            { secretService.delete(path = creationNames.secretPath) },
            { policyService.delete(name = creationNames.secretMetadataPolicy) },
            { policyService.delete(name = creationNames.secretReaderPolicy) },
            { policyService.delete(name = creationNames.secretWriterPolicy) },
            { policyService.delete(name = creationNames.approleIdPolicy) }
        ).forEach { action ->
            runCatching { action() }
        }
    }

}