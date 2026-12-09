package soia.flower.infra.database.dolphin

import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@Configuration
@EnableJpaRepositories(basePackageClasses = [DolphinAccess::class])
class DolphinDataSourceConfiguration