package soia.flower.app.handlers

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import soia.flower.infra.airflow.exceptions.AirflowException
import java.time.Instant

@RestControllerAdvice
class AirflowExceptionHandler {

    /**
     * Only errors the caller can fix keep their status.
     * The rest (such as 401 for the server's own Airflow account) are reported as 502.
     */
    @ExceptionHandler(AirflowException::class)
    fun handleAirflow(e: AirflowException): ProblemDetail {
        val status = when (e.statusCode.value()) {
            400, 422 -> HttpStatus.BAD_REQUEST
            404      -> HttpStatus.NOT_FOUND
            409      -> HttpStatus.CONFLICT
            else     -> HttpStatus.BAD_GATEWAY
        }

        return ProblemDetail.forStatusAndDetail(status, e.message ?: "Airflow request failed").apply {
            title = "Airflow Error"
            setProperty("timestamp", Instant.now().toString())
        }
    }

}
