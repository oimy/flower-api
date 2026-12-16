package soia.flower.infra.asvault.auditor

object AsvaultTokenContextHolder {

    private val currentToken = ThreadLocal<String?>()

    fun setToken(token: String?) {
        currentToken.set(token)
    }

    fun getToken(): String? = currentToken.get()

    fun clear() {
        currentToken.remove()
    }

}