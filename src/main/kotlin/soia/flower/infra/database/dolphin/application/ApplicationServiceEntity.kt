package soia.flower.infra.database.dolphin.application

import jakarta.persistence.*
import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType
import soia.flower.infra.database.dolphin.base.BaseEntity

/**
 * # application_service
 *
 * @property application (application)
 * @property name name
 * @property serviceType service type
 * @property protocolType protocol type
 * @property port service port
 * @property targetPort pod port
 * @property nodePort exposed port
 */
@Entity
@Table(name = "application_service")
class ApplicationServiceEntity(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_srl", updatable = false, nullable = false)
    var application: ApplicationEntity,

    var name: String,

    @Enumerated(value = EnumType.STRING)
    var serviceType: ServiceType,

    @Enumerated(value = EnumType.STRING)
    var protocolType: ProtocolType,

    var port: Short,

    var targetPort: Short,

    var nodePort: Short?,
) :
    BaseEntity()
