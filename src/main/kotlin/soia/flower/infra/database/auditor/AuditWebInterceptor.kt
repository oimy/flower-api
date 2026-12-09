package soia.flower.infra.database.auditor

import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.aspectj.lang.annotation.Aspect
import org.springframework.stereotype.Component
import org.springframework.web.context.request.RequestContextHolder
import org.springframework.web.context.request.ServletRequestAttributes
import org.springframework.web.method.HandlerMethod
import org.springframework.web.servlet.HandlerInterceptor
import soia.flower.infra.database.auditor.annotations.Audited
import java.util.*

@Aspect
@Component
class AuditWebInterceptor : HandlerInterceptor {

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        if (handler !is HandlerMethod) return true

        val audited: Audited = handler.getMethodAnnotation(Audited::class.java) ?: return true
        this.setAuditor(audited.headerName, audited.required)
        return true
    }

    override fun afterCompletion(
        request: HttpServletRequest,
        response: HttpServletResponse,
        handler: Any,
        exception: Exception?,
    ) {
        AuditorContextHolder.clear()
    }

    private fun setAuditor(headerName: String, required: Boolean) {
        require(headerName.isNotBlank()) { "headerName cannot be blank" }

        val request: HttpServletRequest = getServletRequest()
        val createdBy = request.getAuditedBy(headerName = headerName, required = required)
        AuditorContextHolder.setAuditor(auditor = createdBy)
    }

    private fun HttpServletRequest.getAuditedBy(headerName: String, required: Boolean): UUID =
        this.getHeader(headerName)
            .let {
                if (it.isNullOrBlank()) {
                    require(required.not()) { "auditor required" }
                }
                return UUID.fromString(it)
            }

    private fun getServletRequest(): HttpServletRequest =
        (RequestContextHolder.getRequestAttributes() as? ServletRequestAttributes)?.request
            ?: throw IllegalStateException("not found servlet request")

}