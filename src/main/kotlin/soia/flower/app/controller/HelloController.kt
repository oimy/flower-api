package soia.flower.app.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import org.springframework.web.bind.annotation.*
import soia.flower.app.utils.asLocal
import soia.flower.app.utils.asOffset
import java.time.OffsetDateTime

@RestController
@RequestMapping("/hello")
class HelloController {

    @Operation(summary = "Hello check", description = "Simple health check endpoint")
    @GetMapping
    fun hello() = "hello flower!"

    @Operation(
        summary = "Datetime conversion check",
        description = "Checks conversion between OffsetDateTime and LocalDateTime"
    )
    @PostMapping("/datetime")
    fun checkDatetime(@RequestBody datetime: Datetime) = mapOf<String, Any>(
        "local" to datetime.offsetDatetime.asLocal(),
        "localToOffset" to datetime.offsetDatetime.asLocal().asOffset(),
        "localToOffsetToLocal" to datetime.offsetDatetime.asLocal().asOffset().asLocal(),
        "localToOffsetToLocalToOffset" to datetime.offsetDatetime.asLocal().asOffset().asLocal().asOffset()
    )

    data class Datetime(
        @field:Schema(description = "Datetime with offset", example = "2024-12-09T00:27:00+09:00")
        val offsetDatetime: OffsetDateTime,
    )
}