package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_container
 *
 * @property deployment (application_deployment)
 * @property name name
 * @property image docker image name
 * @property entrypoints entrypoint commands
 * @property args entrypoint arguments
 * @property resourceMap cpu/memory requests and limits
 * @property probeMap liveness/readiness/startup probe map
 * @property etcMap etc
 */
@Entity
@Table(name = "application_container")
class ApplicationContainerEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "deployment_srl", updatable = false, nullable = false)
    var deployment: ApplicationDeploymentEntity,

    var name: String,

    var image: String,

    var initialized: Boolean = false,

    @Enumerated(value = EnumType.STRING)
    var imagePullPolicy: ImagePullPolicy,

    @JdbcTypeCode(value = SqlTypes.JSON)
    val entrypoints: MutableList<String>,

    @JdbcTypeCode(value = SqlTypes.JSON)
    val args: MutableList<String>,

    @JdbcTypeCode(value = SqlTypes.JSON)
    val resourceMap: MutableMap<String, Any>,

    @JdbcTypeCode(value = SqlTypes.JSON)
    val probeMap: MutableMap<String, Any>,

    @JdbcTypeCode(value = SqlTypes.JSON)
    val etcMap: MutableMap<String, Any>,
) :
    BaseEntity() {

    @OneToMany(mappedBy = "container", fetch = FetchType.LAZY, cascade = [CascadeType.ALL], orphanRemoval = true)
    val volumeMounts: MutableList<ApplicationVolumeMountEntity> = mutableListOf()

}
