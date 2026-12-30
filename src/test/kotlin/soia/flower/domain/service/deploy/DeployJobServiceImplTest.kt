package soia.flower.domain.service.deploy

import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import jakarta.persistence.EntityNotFoundException
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource
import soia.flower.fixture.applicationEntity
import soia.flower.fixture.buildJobEntity
import soia.flower.fixture.deployJobEntity
import soia.flower.fixture.persisted
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobRepository
import soia.flower.infra.database.dolphin.deploy.ApplicationDeployJobEntity
import soia.flower.infra.database.dolphin.deploy.ApplicationDeployJobRepository
import soia.flower.infra.database.dolphin.deploy.enums.DeployStep
import java.time.LocalDateTime
import java.util.Optional
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

class DeployJobServiceImplTest {

    private val deployJobRepository: ApplicationDeployJobRepository = mockk()
    private val buildJobRepository: ApplicationBuildJobRepository = mockk()
    private val applicationRepository: ApplicationRepository = mockk()
    private val service = DeployJobServiceImpl(deployJobRepository, buildJobRepository, applicationRepository)

    @Nested
    inner class Save {

        @Test
        fun `saves a pending job for the build job and application`() {
            val application = applicationEntity(srl = 1L)
            val buildJob = buildJobEntity(srl = 10L, application = application)
            val saved = slot<ApplicationDeployJobEntity>()
            every { buildJobRepository.findById(10L) } returns Optional.of(buildJob)
            every { applicationRepository.findById(1L) } returns Optional.of(application)
            every { deployJobRepository.save(capture(saved)) } answers { saved.captured.persisted(100L) }

            service.save(buildJobSrl = 10L, applicationSrl = 1L, roleId = "role", secretId = "secret")

            val entity = saved.captured
            assertSame(buildJob, entity.buildJob)
            assertSame(application, entity.application)
            assertEquals("role", entity.roleId)
            assertEquals("secret", entity.secretId)
            assertEquals(JobStatus.PENDING, entity.status)
            assertEquals(DeployStep.WAITING, entity.step)
            assertNull(entity.startedAt)
            assertNull(entity.endedAt)
        }

        @Test
        fun `throws when the build job does not exist`() {
            every { buildJobRepository.findById(10L) } returns Optional.empty()

            assertThrows<EntityNotFoundException> { service.save(10L, 1L, "role", "secret") }
            verify(exactly = 0) { deployJobRepository.save(any()) }
        }

        @Test
        fun `throws when the application does not exist`() {
            every { buildJobRepository.findById(10L) } returns Optional.of(buildJobEntity(srl = 10L))
            every { applicationRepository.findById(1L) } returns Optional.empty()

            assertThrows<EntityNotFoundException> { service.save(10L, 1L, "role", "secret") }
            verify(exactly = 0) { deployJobRepository.save(any()) }
        }

    }

    @Nested
    inner class PollPending {

        @Test
        fun `claims the pending job and records startedAt`() {
            val entity = deployJobEntity(srl = 100L)
            every { deployJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked() } returns 100L
            every { deployJobRepository.findById(100L) } returns Optional.of(entity)

            val before = LocalDateTime.now()
            val job = service.pollPending()
            val after = LocalDateTime.now()

            assertNotNull(job)
            assertEquals(100L, job.srl)
            assertEquals(10L, job.buildJobSrl)
            assertEquals(1L, job.applicationSrl)
            assertEquals(JobStatus.PROGRESS, job.status)
            assertEquals(JobStatus.PROGRESS, entity.status)
            assertBetween(before, after, entity.startedAt)
            assertNull(entity.endedAt)
        }

        @Test
        fun `returns null when no job is pending`() {
            every { deployJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked() } returns null

            assertNull(service.pollPending())
            verify(exactly = 0) { deployJobRepository.findById(any()) }
        }

        @Test
        fun `throws when the selected job cannot be loaded`() {
            every { deployJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked() } returns 100L
            every { deployJobRepository.findById(100L) } returns Optional.empty()

            assertThrows<EntityNotFoundException> { service.pollPending() }
        }

    }

    @Nested
    inner class Find {

        @Test
        fun `findAllByOrderByModifiedAtDesc keeps the repository order`() {
            every { deployJobRepository.findAllByOrderByModifiedAtDesc() } returns
                listOf(deployJobEntity(srl = 102L), deployJobEntity(srl = 101L))

            assertEquals(listOf(102L, 101L), service.findAllByOrderByModifiedAtDesc().map { it.srl })
        }

        @Test
        fun `findAllByStatus queries the given status`() {
            every { deployJobRepository.findAllByStatus(JobStatus.PROGRESS) } returns
                listOf(deployJobEntity(srl = 101L, status = JobStatus.PROGRESS))

            assertEquals(listOf(101L), service.findAllByStatus(JobStatus.PROGRESS).map { it.srl })
        }

    }

    @Suppress("DEPRECATION")
    @Nested
    inner class Start {

        @Test
        fun `starts a pending job`() {
            val entity = givenJob(JobStatus.PENDING)

            service.start(100L)

            assertEquals(JobStatus.PROGRESS, entity.status)
        }

        @ParameterizedTest
        @EnumSource(JobStatus::class, names = ["PENDING"], mode = EnumSource.Mode.EXCLUDE)
        fun `rejects a job that is not pending`(status: JobStatus) {
            val entity = givenJob(status)

            assertThrows<IllegalArgumentException> { service.start(100L) }
            assertEquals(status, entity.status)
        }

    }

    @Test
    fun `progress updates the step and message`() {
        val entity = givenJob(JobStatus.PROGRESS)

        service.progress(100L, DeployStep.CONTAINER_CREATING, "creating")

        assertEquals(DeployStep.CONTAINER_CREATING, entity.step)
        assertEquals("creating", entity.message)
        assertEquals(JobStatus.PROGRESS, entity.status)
    }

    @Nested
    inner class Finish {

        @Test
        fun `success completes the job and records endedAt`() {
            val entity = givenJob(JobStatus.PROGRESS)

            val before = LocalDateTime.now()
            service.success(100L)
            val after = LocalDateTime.now()

            assertEquals(JobStatus.SUCCESS, entity.status)
            assertBetween(before, after, entity.endedAt)
        }

        @Test
        fun `fail stores the reason and records endedAt`() {
            val entity = givenJob(JobStatus.PROGRESS)

            val before = LocalDateTime.now()
            service.fail(100L, "boom")
            val after = LocalDateTime.now()

            assertEquals(JobStatus.FAIL, entity.status)
            assertEquals("boom", entity.reason)
            assertBetween(before, after, entity.endedAt)
        }

        @ParameterizedTest
        @EnumSource(JobStatus::class, names = ["PROGRESS"], mode = EnumSource.Mode.EXCLUDE)
        fun `leaves endedAt untouched when the job is not in progress`(status: JobStatus) {
            val entity = givenJob(status)

            assertThrows<IllegalArgumentException> { service.success(100L) }
            assertThrows<IllegalArgumentException> { service.fail(100L, "boom") }
            assertEquals(status, entity.status)
            assertNull(entity.endedAt)
        }

    }

    @Suppress("DEPRECATION")
    @Test
    fun `updates throw when the job does not exist`() {
        every { deployJobRepository.findById(100L) } returns Optional.empty()

        assertThrows<EntityNotFoundException> { service.start(100L) }
        assertThrows<EntityNotFoundException> { service.progress(100L, DeployStep.RUNNING, null) }
        assertThrows<EntityNotFoundException> { service.success(100L) }
        assertThrows<EntityNotFoundException> { service.fail(100L, "boom") }
    }

    private fun givenJob(status: JobStatus): ApplicationDeployJobEntity =
        deployJobEntity(srl = 100L, status = status)
            .also { every { deployJobRepository.findById(100L) } returns Optional.of(it) }

    private fun assertBetween(from: LocalDateTime, to: LocalDateTime, actual: LocalDateTime?) {
        assertNotNull(actual)
        assertTrue(actual in from..to, "expected $actual to be between $from and $to")
    }

}
