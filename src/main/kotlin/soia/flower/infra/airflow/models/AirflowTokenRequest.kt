package soia.flower.infra.airflow.models

data class AirflowTokenRequest(
    val username: String,
    val password: String,
)
