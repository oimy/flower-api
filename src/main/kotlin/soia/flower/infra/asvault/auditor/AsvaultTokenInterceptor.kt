package soia.flower.infra.asvault.auditor

import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.aspectj.lang.annotation.Aspect
import org.springframework.stereotype.Component
import org.springframework.web.context.request.RequestContextHolder
import org.springframework.web.context.request.ServletRequestAttributes
import org.springframework.web.method.HandlerMethod
import org.springframework.web.servlet.HandlerInterceptor
import soia.flower.infra.asvault.auditor.annotations.Asvault

@Aspect
@Component
class AsvaultTokenInterceptor : HandlerInterceptor {

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        if (handler !is HandlerMethod) return true

        val audited: Asvault = handler.getMethodAnnotation(Asvault::class.java) ?: return true
        this.setAuditor(audited.headerName, audited.required)
        return true
    }

    override fun afterCompletion(
        request: HttpServletRequest,
        response: HttpServletResponse,
        handler: Any,
        exception: Exception?,
    ) {
        AsvaultTokenContextHolder.clear()
    }

    private fun setAuditor(headerName: String, required: Boolean) {
        require(headerName.isNotBlank()) { "headerName cannot be blank" }

        val request: HttpServletRequest = getServletRequest()
        val token: String = request.getToken(headerName = headerName, required = required)
        AsvaultTokenContextHolder.setToken(token = token)
    }

    private fun HttpServletRequest.getToken(headerName: String, required: Boolean): String =
        this.getHeader(headerName)
            .let {
                if (it.isNullOrBlank()) {
                    require(required.not()) { "auditor required" }
                }
                return it
            }

    private fun getServletRequest(): HttpServletRequest =
        (RequestContextHolder.getRequestAttributes() as? ServletRequestAttributes)?.request
            ?: throw IllegalStateException("not found servlet request")

}