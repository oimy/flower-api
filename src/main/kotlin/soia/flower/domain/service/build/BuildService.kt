package soia.flower.domain.service.build

import soia.flower.domain.service.build.values.BuildJob

interface BuildService {

    fun create(applicationSrl: Long, imageTag: String): BuildJob

}