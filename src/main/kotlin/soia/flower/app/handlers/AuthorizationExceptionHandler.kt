package soia.flower.app.handlers

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import soia.flower.infra.asvault.exceptions.VaultAuthorizationException
import java.time.Instant

@RestControllerAdvice
class AuthorizationExceptionHandler {

    @ExceptionHandler(VaultAuthorizationException::class)
    fun handleAuthorizationDenied(e: VaultAuthorizationException): ProblemDetail {
        return ProblemDetail.forStatusAndDetail(
            HttpStatus.UNAUTHORIZED,
            e.message ?: "Unauthorized"
        ).apply {
            title = "Unauthorized"
            setProperty("timestamp", Instant.now().toString())
        }
    }

}