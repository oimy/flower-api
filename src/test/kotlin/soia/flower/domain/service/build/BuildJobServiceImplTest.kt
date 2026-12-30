package soia.flower.domain.service.build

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
import soia.flower.fixture.persisted
import soia.flower.infra.database.dolphin.application.ApplicationRepository
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobRepository
import soia.flower.infra.database.dolphin.build.enums.BuildStep
import java.time.LocalDateTime
import java.util.Optional
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class BuildJobServiceImplTest {

    private val buildJobRepository: ApplicationBuildJobRepository = mockk()
    private val applicationRepository: ApplicationRepository = mockk()
    private val service = BuildJobServiceImpl(buildJobRepository, applicationRepository)

    @Nested
    inner class Save {

        @Test
        fun `saves a pending job for the application`() {
            val saved = slot<ApplicationBuildJobEntity>()
            every { applicationRepository.findBySrlFetchEager(1L) } returns applicationEntity(srl = 1L)
            every { buildJobRepository.save(capture(saved)) } answers { saved.captured.persisted(10L) }

            val job = service.save(applicationSrl = 1L, imageTag = "flower:2.0.0")

            assertEquals(10L, job.srl)
            assertEquals(1L, job.applicationSrl)
            assertEquals("flower:2.0.0", job.imageTag)
            assertEquals(JobStatus.PENDING, job.status)
            assertEquals(BuildStep.DOWNLOAD, job.step)
            assertNull(job.startedAt)
            assertNull(job.endedAt)
        }

        @Test
        fun `throws when the application does not exist`() {
            every { applicationRepository.findBySrlFetchEager(1L) } returns null

            assertThrows<EntityNotFoundException> { service.save(1L, "flower:2.0.0") }
            verify(exactly = 0) { buildJobRepository.save(any()) }
        }

    }

    @Nested
    inner class PollPending {

        @Test
        fun `claims the pending job and records startedAt`() {
            val entity = buildJobEntity(srl = 10L)
            every { buildJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked() } returns 10L
            every { buildJobRepository.findById(10L) } returns Optional.of(entity)

            val before = LocalDateTime.now()
            val job = service.pollPending()
            val after = LocalDateTime.now()

            assertNotNull(job)
            assertEquals(10L, job.srl)
            assertEquals(JobStatus.PROGRESS, job.status)
            assertEquals(JobStatus.PROGRESS, entity.status)
            assertBetween(before, after, entity.startedAt)
            assertEquals(entity.startedAt, job.startedAt)
            assertNull(job.endedAt)
        }

        @Test
        fun `returns null when no job is pending`() {
            every { buildJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked() } returns null

            assertNull(service.pollPending())
            verify(exactly = 0) { buildJobRepository.findById(any()) }
        }

        @Test
        fun `throws when the selected job cannot be loaded`() {
            every { buildJobRepository.findSrlByStatusIsPendingOrderByCreatedAtAscForUpdateSkipLocked() } returns 10L
            every { buildJobRepository.findById(10L) } returns Optional.empty()

            assertThrows<EntityNotFoundException> { service.pollPending() }
        }

    }

    @Nested
    inner class Find {

        @Test
        fun `findBySrl returns the job`() {
            every { buildJobRepository.findById(10L) } returns Optional.of(buildJobEntity(srl = 10L))

            assertEquals(10L, service.findBySrl(10L).srl)
        }

        @Test
        fun `findBySrl throws when the job does not exist`() {
            every { buildJobRepository.findById(10L) } returns Optional.empty()

            assertThrows<EntityNotFoundException> { service.findBySrl(10L) }
        }

        @Test
        fun `findAllByOrderByModifiedAtDesc keeps the repository order`() {
            every { buildJobRepository.findAllByOrderByModifiedAtDesc() } returns
                listOf(buildJobEntity(srl = 12L), buildJobEntity(srl = 11L))

            assertEquals(listOf(12L, 11L), service.findAllByOrderByModifiedAtDesc().map { it.srl })
        }

        @Test
        fun `findAllByStatus queries the given status`() {
            every { buildJobRepository.findAllByStatus(JobStatus.PROGRESS) } returns
                listOf(buildJobEntity(srl = 11L, status = JobStatus.PROGRESS))

            assertEquals(listOf(11L), service.findAllByStatus(JobStatus.PROGRESS).map { it.srl })
        }

    }

    @Nested
    inner class Start {

        @Test
        fun `starts a pending job and records startedAt`() {
            val entity = givenJob(JobStatus.PENDING)

            val before = LocalDateTime.now()
            service.start(10L)
            val after = LocalDateTime.now()

            assertEquals(JobStatus.PROGRESS, entity.status)
            assertBetween(before, after, entity.startedAt)
        }

        @ParameterizedTest
        @EnumSource(JobStatus::class, names = ["PENDING"], mode = EnumSource.Mode.EXCLUDE)
        fun `rejects a job that is not pending`(status: JobStatus) {
            val entity = givenJob(status)

            assertThrows<IllegalStateException> { service.start(10L) }
            assertEquals(status, entity.status)
            assertNull(entity.startedAt)
        }

    }

    @Test
    fun `progress updates the step and message`() {
        val entity = givenJob(JobStatus.PROGRESS)

        service.progress(10L, BuildStep.PUSH, "pushing")

        assertEquals(BuildStep.PUSH, entity.step)
        assertEquals("pushing", entity.message)
        assertEquals(JobStatus.PROGRESS, entity.status)
    }

    @Nested
    inner class Finish {

        @Test
        fun `success completes the job and records endedAt`() {
            val entity = givenJob(JobStatus.PROGRESS)

            val before = LocalDateTime.now()
            service.success(10L)
            val after = LocalDateTime.now()

            assertEquals(JobStatus.SUCCESS, entity.status)
            assertBetween(before, after, entity.endedAt)
        }

        @Test
        fun `fail stores the reason and records endedAt`() {
            val entity = givenJob(JobStatus.PROGRESS)

            val before = LocalDateTime.now()
            service.fail(10L, "boom")
            val after = LocalDateTime.now()

            assertEquals(JobStatus.FAIL, entity.status)
            assertEquals("boom", entity.reason)
            assertBetween(before, after, entity.endedAt)
        }

        @ParameterizedTest
        @EnumSource(JobStatus::class, names = ["PROGRESS"], mode = EnumSource.Mode.EXCLUDE)
        fun `leaves endedAt untouched when the job is not in progress`(status: JobStatus) {
            val entity = givenJob(status)

            assertThrows<IllegalArgumentException> { service.success(10L) }
            assertThrows<IllegalArgumentException> { service.fail(10L, "boom") }
            assertEquals(status, entity.status)
            assertNull(entity.endedAt)
        }

    }

    @Test
    fun `updates throw when the job does not exist`() {
        every { buildJobRepository.findById(10L) } returns Optional.empty()

        assertThrows<EntityNotFoundException> { service.start(10L) }
        assertThrows<EntityNotFoundException> { service.progress(10L, BuildStep.BUILD, null) }
        assertThrows<EntityNotFoundException> { service.success(10L) }
        assertThrows<EntityNotFoundException> { service.fail(10L, "boom") }
    }

    private fun givenJob(status: JobStatus): ApplicationBuildJobEntity =
        buildJobEntity(srl = 10L, status = status)
            .also { every { buildJobRepository.findById(10L) } returns Optional.of(it) }

    private fun assertBetween(from: LocalDateTime, to: LocalDateTime, actual: LocalDateTime?) {
        assertNotNull(actual)
        assertTrue(actual in from..to, "expected $actual to be between $from and $to")
    }

}
