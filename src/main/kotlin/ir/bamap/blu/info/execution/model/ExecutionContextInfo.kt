package ir.bamap.blu.info.execution.model

open class ExecutionContextInfo(
    open val id: Any = 0L
) {

    open fun getLogArguments(): Map<String, Any?> = mapOf("id" to id, "context" to "schedule")
}