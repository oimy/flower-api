package soia.flower.infra.asvault.exceptions

class VaultAuthorizationException(message: String = "", cause: Throwable? = null) : RuntimeException(message, cause)