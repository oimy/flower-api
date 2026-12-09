package soia.flower.infra.swagger

import org.springdoc.core.utils.SpringDocUtils
import org.springframework.context.annotation.Configuration
import soia.flower.infra.database.auditor.annotations.AuditedBy

@Configuration
class OpenApiConfiguration {
    init {
        SpringDocUtils.getConfig()
            .addAnnotationsToIgnore(AuditedBy::class.java)
    }
}