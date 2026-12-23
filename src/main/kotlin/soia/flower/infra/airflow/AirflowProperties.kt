package soia.flower.infra.airflow

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "airflow")
data class AirflowProperties(
    val url: String,
    val username: String,
    val password: String,
)
