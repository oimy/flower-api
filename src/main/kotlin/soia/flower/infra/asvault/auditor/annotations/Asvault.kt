package soia.flower.infra.asvault.auditor.annotations


@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class Asvault(
    val headerName: String = "X-Vault-Token",
    val required: Boolean = true,
)