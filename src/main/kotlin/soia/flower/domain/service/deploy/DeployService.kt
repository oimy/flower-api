package soia.flower.domain.service.deploy

interface DeployService {

    fun create(buildJobSrl: Long, applicationSrl: Long, roleId: String, secretId: String)

}