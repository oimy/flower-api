package soia.flower.domain.service.build

import soia.flower.domain.service.build.values.BuildJob
import soia.flower.infra.database.dolphin.base.enums.JobStatus
import soia.flower.infra.database.dolphin.build.enums.BuildStep

interface BuildJobService {

    fun save(applicationSrl: Long, imageTag: String): BuildJob

    fun pollPending(): BuildJob?

    fun findBySrl(srl: Long): BuildJob

    fun findAllByOrderByModifiedAtDesc(): List<BuildJob>

    fun findAllByStatus(status: JobStatus): List<BuildJob>

    fun start(srl: Long)

    fun progress(srl: Long, step: BuildStep, message: String?)

    fun success(srl: Long)

    fun fail(srl: Long, reason: String)

}