package soia.flower.domain.service.build

import soia.flower.domain.service.build.values.BuildJob

interface BuildService {

    fun save(applicationSrl: Long, imageTag: String): BuildJob

}