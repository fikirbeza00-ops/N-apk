
package com.naol.bot

object ErrorConsole {

    private val messages = mutableListOf<String>()

    @Synchronized
    fun log(message: String) {
        val time = System.currentTimeMillis()
        messages.add("[$time] INFO: $message")
    }

    @Synchronized
    fun error(message: String) {
        val time = System.currentTimeMillis()
        messages.add("[$time] ERROR: $message")
    }

    @Synchronized
    fun getLogs(): String {
        return messages.takeLast(100).joinToString("\n")
    }

    @Synchronized
    fun clear() {
        messages.clear()
    }
}
