package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.Application
import soia.flower.domain.service.application.values.ApplicationFetch
import soia.flower.infra.database.dolphin.application.ApplicationEntity

interface ApplicationService {

    fun save(name: String, namespace: String, comment: String, version: String): ApplicationEntity

    fun findAll(): List<Application>

    fun findBySrlFetch(srl: Long): ApplicationFetch

    fun findByNameFetch(name: String): ApplicationFetch

    fun delete(srl: Long)

}