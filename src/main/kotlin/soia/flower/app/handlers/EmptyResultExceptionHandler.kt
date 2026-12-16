package soia.flower.app.handlers

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import soia.flower.infra.asvault.exceptions.VaultEmptyResultException
import java.time.Instant

@RestControllerAdvice
class EmptyResultExceptionHandler {

    @ExceptionHandler(VaultEmptyResultException::class)
    fun handleEmptyResult(e: VaultEmptyResultException): ProblemDetail {
        return ProblemDetail.forStatusAndDetail(
            HttpStatus.NO_CONTENT,
            e.message ?: "empty resultset"
        ).apply {
            title = "No Content"
            setProperty("timestamp", Instant.now().toString())
        }
    }

}