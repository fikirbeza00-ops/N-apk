
package com.naol.bot

object BotState {

    @Volatile
    var isRunning: Boolean = false

    @Volatile
    var isTestMode: Boolean = true

    @Volatile
    var currentStatus: String = "READY"

    @Volatile
    var lastSignal: String = "NONE"

    fun start() {
        isRunning = true
        currentStatus = "RUNNING"
    }

    fun stop() {
        isRunning = false
        currentStatus = "STOPPED"
    }

    fun reset() {
        isRunning = false
        isTestMode = true
        currentStatus = "READY"
        lastSignal = "NONE"
    }
}
