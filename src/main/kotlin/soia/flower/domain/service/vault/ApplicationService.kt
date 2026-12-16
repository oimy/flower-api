package soia.flower.domain.service.vault

interface ApplicationService {

    fun create(name: String, usernames: List<String>)

    fun list(): List<String>

    fun delete(name: String)

}