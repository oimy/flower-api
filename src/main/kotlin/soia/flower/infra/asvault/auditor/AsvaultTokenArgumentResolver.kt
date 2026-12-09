package soia.flower.infra.asvault.auditor

import org.springframework.core.MethodParameter
import org.springframework.stereotype.Component
import org.springframework.web.bind.support.WebDataBinderFactory
import org.springframework.web.context.request.NativeWebRequest
import org.springframework.web.method.support.HandlerMethodArgumentResolver
import org.springframework.web.method.support.ModelAndViewContainer
import soia.flower.infra.asvault.auditor.annotations.AsvaultToken
import soia.flower.infra.asvault.exceptions.VaultAuthorizationException

@Component
class AsvaultTokenArgumentResolver : HandlerMethodArgumentResolver {

    override fun supportsParameter(parameter: MethodParameter): Boolean =
        parameter.hasParameterAnnotation(AsvaultToken::class.java)
            && parameter.parameterType == String::class.java

    override fun resolveArgument(
        parameter: MethodParameter,
        mavContainer: ModelAndViewContainer?,
        webRequest: NativeWebRequest,
        binderFactory: WebDataBinderFactory?,
    ): String = webRequest.getHeader("X-Vault-Token")
        ?: throw VaultAuthorizationException("could not resolve token parameter: ${parameter.parameterType}")

}