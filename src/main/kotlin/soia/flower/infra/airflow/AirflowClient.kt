package soia.flower.infra.airflow

import org.springframework.http.HttpStatusCode
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body
import soia.flower.domain.log.Logging
import soia.flower.infra.airflow.exceptions.AirflowException
import soia.flower.infra.airflow.models.AirflowDagRunRequest
import soia.flower.infra.airflow.models.AirflowDagRunResponse
import soia.flower.infra.airflow.models.AirflowTokenRequest
import soia.flower.infra.airflow.models.AirflowTokenResponse
import java.nio.charset.StandardCharsets

@Component
class AirflowClient(
    private val airflowRestClient: RestClient,
    private val airflowProperties: AirflowProperties,
) {

    companion object : Logging()

    fun login(): String {
        val tokenRequest = AirflowTokenRequest(
            username = airflowProperties.username,
            password = airflowProperties.password,
        )

        return airflowRestClient.post()
            .uri("/auth/token")
            .body(tokenRequest)
            .retrieve()
            .throwAirflowExceptionOnError()
            .body<AirflowTokenResponse>()
            ?.accessToken
            ?: throw IllegalStateException("Failed to get Airflow token")
    }

    fun triggerDag(dagId: String, conf: Map<String, Any?>, token: String): AirflowDagRunResponse =
        airflowRestClient.post()
            .uri("/api/v2/dags/{dagId}/dagRuns", dagId)
            .headers { headers -> headers.setBearerAuth(token) }
            .body(AirflowDagRunRequest(logicalDate = null, conf = conf))
            .retrieve()
            .throwAirflowExceptionOnError()
            .body<AirflowDagRunResponse>()
            ?: throw IllegalStateException("Failed to get Airflow DAG run")

    private fun RestClient.ResponseSpec.throwAirflowExceptionOnError(): RestClient.ResponseSpec =
        this.onStatus(HttpStatusCode::isError) { request, response ->
            val errorBody = response.body.readAllBytes()
                .toString(StandardCharsets.UTF_8)
                .ifBlank { response.statusText }
                .trim()

            log.error { "method: ${request.method}, path: ${request.uri.path}, status: ${response.statusCode.value()}, error: $errorBody" }

            throw AirflowException(statusCode = response.statusCode, message = errorBody)
        }
}
