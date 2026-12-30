package soia.flower.fixture

import org.springframework.test.util.ReflectionTestUtils
import soia.flower.infra.database.dolphin.application.ApplicationEntity
import soia.flower.infra.database.dolphin.base.BaseEntity
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.ApplicationBuildJobEntity
import soia.flower.infra.database.dolphin.deploy.ApplicationDeployJobEntity
import java.time.LocalDateTime
import java.util.UUID

val AUDITOR: UUID = UUID.fromString("00000000-0000-0000-0000-000000000001")
val CREATED_AT: LocalDateTime = LocalDateTime.of(2026, 1, 1, 0, 0)

fun applicationEntity(srl: Long = 1L): ApplicationEntity =
    ApplicationEntity(name = "flower", namespace = "soia", comment = "comment", version = "1.0.0")
        .persisted(srl)

fun buildJobEntity(
    srl: Long = 10L,
    status: JobStatus = JobStatus.PENDING,
    application: ApplicationEntity = applicationEntity(),
): ApplicationBuildJobEntity =
    ApplicationBuildJobEntity(application = application, imageTag = "flower:1.0.0")
        .apply { this.status = status }
        .persisted(srl)

fun deployJobEntity(
    srl: Long = 100L,
    status: JobStatus = JobStatus.PENDING,
    application: ApplicationEntity = applicationEntity(),
    buildJob: ApplicationBuildJobEntity = buildJobEntity(application = application),
): ApplicationDeployJobEntity =
    ApplicationDeployJobEntity(
        buildJob = buildJob,
        application = application,
        roleId = "role-id",
        secretId = "secret-id",
    )
        .apply { this.status = status }
        .persisted(srl)

/** Fills in the values that JPA and auditing would set when the entity is saved. */
fun <T : BaseEntity> T.persisted(srl: Long): T = apply {
    ReflectionTestUtils.setField(this, "srl", srl)
    createdBy = AUDITOR
    modifiedBy = AUDITOR
    createdAt = CREATED_AT
    modifiedAt = CREATED_AT
}
