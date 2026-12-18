package soia.flower.app.handlers

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.net.URI

@RestControllerAdvice
class IllegalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgument(e: IllegalArgumentException): ResponseEntity<ProblemDetail> {
        val body = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            e.message ?: "잘못된 요청 파라미터입니다."
        ).apply {
            title = "Bad Request"
            type = URI.create("about:blank")
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body)
    }

    @ExceptionHandler(IllegalStateException::class)
    fun handleIllegalState(e: IllegalStateException): ResponseEntity<ProblemDetail> {
        val body = ProblemDetail.forStatusAndDetail(
            HttpStatus.CONFLICT,
            e.message ?: "현재 상태에서 처리할 수 없는 요청입니다."
        ).apply {
            title = "Conflict"
            type = URI.create("about:blank")
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body)
    }
}