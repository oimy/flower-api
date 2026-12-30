package soia.flower.domain.service.application

import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Nested
import soia.flower.fixture.applicationEntity
import soia.flower.fixture.persisted
import soia.flower.infra.database.dolphin.application.ApplicationDeploymentEntity
import soia.flower.infra.database.dolphin.application.ApplicationDeploymentRepository
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DeploymentServiceImplTest {

    private val deploymentRepository: ApplicationDeploymentRepository = mockk()
    private val applicationRepository: ApplicationRepository = mockk()
    private val service = DeploymentServiceImpl(deploymentRepository, applicationRepository)

    @Nested
    inner class SaveContainer {

        @Test
        fun `keeps every requested setting on the new container`() {
            val application = applicationEntity(srl = 1L)
            val deployment = ApplicationDeploymentEntity(
                application = application,
                replicas = 1,
                terminationGracePeriodSeconds = 30,
            ).persisted(2L)
            application.deployment = deployment
            every { applicationRepository.findBySrlFetchEager(1L) } returns application

            service.saveContainer(
                applicationSrl = 1L,
                deploymentSrl = 2L,
                name = "migration",
                image = "soia/migration",
                imagePullPolicy = ImagePullPolicy.ALWAYS,
                initialized = true,
                entrypoints = listOf("sh"),
                args = listOf("-c", "migrate"),
                resourceMap = mapOf("limits" to mapOf("cpu" to "200m")),
                probeMap = mapOf("startupProbe" to mapOf("periodSeconds" to 10)),
                etcMap = mapOf("workingDir" to "/app"),
            )

            val container = deployment.containers.single()
            assertEquals("migration", container.name)
            assertEquals("soia/migration", container.image)
            assertEquals(ImagePullPolicy.ALWAYS, container.imagePullPolicy)
            assertTrue(container.initialized)
            assertEquals(listOf("sh"), container.entrypoints.toList())
            assertEquals(listOf("-c", "migrate"), container.args.toList())
            assertEquals(mapOf<String, Any>("limits" to mapOf("cpu" to "200m")), container.resourceMap.toMap())
            assertEquals(
                mapOf<String, Any>("startupProbe" to mapOf("periodSeconds" to 10)),
                container.probeMap.toMap(),
            )
            assertEquals(mapOf<String, Any>("workingDir" to "/app"), container.etcMap.toMap())
        }
    }
}
