package soia.flower.infra.database.dolphin.base

import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource
import soia.flower.fixture.buildJobEntity
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class JobEntityTest {

    @Test
    fun `progress moves a pending job to PROGRESS`() {
        val job = buildJobEntity(status = JobStatus.PENDING)

        job.progress()

        assertEquals(JobStatus.PROGRESS, job.status)
    }

    @ParameterizedTest
    @EnumSource(JobStatus::class, names = ["PENDING"], mode = EnumSource.Mode.EXCLUDE)
    fun `progress rejects a job that is not pending`(status: JobStatus) {
        val job = buildJobEntity(status = status)

        assertThrows<IllegalArgumentException> { job.progress() }
        assertEquals(status, job.status)
    }

    @ParameterizedTest
    @EnumSource(JobStatus::class, names = ["PENDING"], mode = EnumSource.Mode.EXCLUDE)
    fun `restart moves a job that already started to PROGRESS`(status: JobStatus) {
        val job = buildJobEntity(status = status)

        job.restart()

        assertEquals(JobStatus.PROGRESS, job.status)
    }

    @Test
    fun `restart rejects a pending job`() {
        val job = buildJobEntity(status = JobStatus.PENDING)

        assertThrows<IllegalArgumentException> { job.restart() }
        assertEquals(JobStatus.PENDING, job.status)
    }

    @Test
    fun `success moves a job in progress to SUCCESS`() {
        val job = buildJobEntity(status = JobStatus.PROGRESS)

        job.success()

        assertEquals(JobStatus.SUCCESS, job.status)
    }

    @ParameterizedTest
    @EnumSource(JobStatus::class, names = ["PROGRESS"], mode = EnumSource.Mode.EXCLUDE)
    fun `success rejects a job that is not in progress`(status: JobStatus) {
        val job = buildJobEntity(status = status)

        assertThrows<IllegalArgumentException> { job.success() }
        assertEquals(status, job.status)
    }

    @Test
    fun `fail moves a job in progress to FAIL and keeps the reason`() {
        val job = buildJobEntity(status = JobStatus.PROGRESS)

        job.fail("boom")

        assertEquals(JobStatus.FAIL, job.status)
        assertEquals("boom", job.reason)
    }

    @ParameterizedTest
    @EnumSource(JobStatus::class, names = ["PROGRESS"], mode = EnumSource.Mode.EXCLUDE)
    fun `fail rejects a job that is not in progress`(status: JobStatus) {
        val job = buildJobEntity(status = status)

        assertThrows<IllegalArgumentException> { job.fail("boom") }
        assertEquals(status, job.status)
        assertNull(job.reason)
    }

}
