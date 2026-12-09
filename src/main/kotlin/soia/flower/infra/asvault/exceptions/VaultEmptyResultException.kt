package soia.flower.infra.asvault.exceptions

class VaultEmptyResultException(message: String = "", cause: Throwable? = null) : RuntimeException(message, cause)