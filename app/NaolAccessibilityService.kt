
package com.naol.bot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class NaolAccessibilityService :
    AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()

        ErrorConsole.log(
            "Accessibility service connected"
        )
    }

    override fun onAccessibilityEvent(
        event: AccessibilityEvent?
    ) {

        if (event == null) return

        when (event.eventType) {

            AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED -> {
                ErrorConsole.log(
                    "Window state changed"
                )
            }

            AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED -> {
                ErrorConsole.log(
                    "Window content changed"
                )
            }
        }
    }

    override fun onInterrupt() {
        ErrorConsole.log(
            "Accessibility service interrupted"
        )
    }
}
