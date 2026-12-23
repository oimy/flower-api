package soia.flower.infra.airflow.exceptions

import org.springframework.http.HttpStatusCode

/**
 * @property statusCode status code that Airflow responded with
 */
class AirflowException(
    val statusCode: HttpStatusCode,
    message: String,
) : RuntimeException(message)
