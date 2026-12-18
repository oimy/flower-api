package soia.flower.domain.service.application

import soia.flower.domain.service.application.values.SecretStorage
import soia.flower.infra.database.dolphin.application.enums.SecretFormType

interface SecretStorageService {

    fun save(applicationSrl: Long, name: String, path: String, fileName: String, formType: SecretFormType)

    fun findAllByApplication(applicationSrl: Long): List<SecretStorage>

    fun modify(srl: Long, name: String, path: String, fileName: String, formType: SecretFormType)

    fun delete(applicationSrl: Long, secretStorageSrl: Long)

}
