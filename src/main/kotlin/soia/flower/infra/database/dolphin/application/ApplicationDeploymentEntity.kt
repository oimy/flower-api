package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import org.springframework.dao.DataIntegrityViolationException
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_deployment
 *
 * @property application (application)
 * @property replicas replicas count
 * @property terminationGracePeriodSeconds termination grace period seconds
 * @property etcMap etc
 * @throws DataIntegrityViolationException if the application already has a deployment
 */
@Entity
@Table(name = "application_deployment")
class ApplicationDeploymentEntity(
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_srl", updatable = false, nullable = false)
    var application: ApplicationEntity,

    var replicas: Int,

    var terminationGracePeriodSeconds: Int,

    @JdbcTypeCode(value = SqlTypes.JSON)
    var etcMap: Map<String, Any> = mapOf(),
) :
    BaseEntity() {

    @OneToMany(mappedBy = "deployment", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val containers: MutableList<ApplicationContainerEntity> = mutableListOf()

}
