package soia.flower.domain.service.build

import soia.flower.domain.service.build.values.BuildJob
import soia.flower.infra.database.dolphin.build.enums.BuildStep

interface BuildJobService {

    fun save(applicationSrl: Long, imageTag: String): BuildJob

    fun findAllByOrderByModifiedAtDesc(): List<BuildJob>

    fun getPendingJobs(): List<BuildJob>

    fun download(srl: Long)

    fun progress(srl: Long, step: BuildStep, message: String?)

    fun done(srl: Long, message: String)

    fun error(srl: Long, message: String)

}