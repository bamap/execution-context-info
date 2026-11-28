package ir.bamap.blu.info.execution.model

open class RequestInfo(
    override val id: String = "",
    open val uri: String = "",
    open val method: String = "",
    open val username: String = "",
): ExecutionContextInfo() {
    override fun getLogArguments(): Map<String, Any?> {
        return mapOf(
            "id" to id,
            "uri" to uri,
            "method" to method,
            "username" to username,
            "context" to "request"
        )
    }
}