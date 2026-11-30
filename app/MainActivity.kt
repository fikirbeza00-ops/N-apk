
package com.naol.bot

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var statusText: TextView
    private lateinit var editor: EditText
    private lateinit var consoleText: TextView

    private val engine = StrategyEngine()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createDashboard()
    }

    private fun createDashboard() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(12, 15, 20))
        }

        val title = TextView(this).apply {
            text = "N BOT"
            textSize = 30f
            setTextColor(Color.rgb(80, 255, 150))
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            text = "Status: READY"
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(0, 20, 0, 20)
        }

        editor = EditText(this).apply {
            hint = "Paste your strategy code here..."
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setBackgroundColor(Color.rgb(28, 32, 40))
            gravity = Gravity.TOP
            minLines = 8
            setPadding(16, 16, 16, 16)
        }

        val runButton = makeButton("RUN TEST") {
            runBotTest()
        }

        val stopButton = makeButton("STOP BOT") {
            BotState.stop()
            updateStatus()
            ErrorConsole.log("Bot stopped")
        }

        val overlayButton = makeButton("ENABLE FLOATING N") {
            enableFloatingButton()
        }

        val permissionButton = makeButton("OPEN ACCESSIBILITY SETTINGS") {
            openAccessibilitySettings()
        }

        val consoleTitle = TextView(this).apply {
            text = "ERROR / LOG CONSOLE"
            textSize = 16f
            setTextColor(Color.rgb(80, 255, 150))
            setPadding(0, 20, 0, 10)
        }

        consoleText = TextView(this).apply {
            text = "Console ready..."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(12, 12, 12, 12)
            setBackgroundColor(Color.rgb(20, 24, 30))
        }

        val scroll = ScrollView(this)
        scroll.addView(consoleText)

        root.addView(title)
        root.addView(statusText)
        root.addView(editor)

        root.addView(runButton)
        root.addView(stopButton)
        root.addView(overlayButton)
        root.addView(permissionButton)

        root.addView(consoleTitle)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }

    private fun makeButton(
        label: String,
        action: () -> Unit
    ): Button {

        return Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(20, 130, 75))

            setOnClickListener {
                action()
                refreshConsole()
            }
        }
    }

    private fun runBotTest() {

        val code = editor.text.toString()

        val result = engine.runTest(code)

        if (result.success) {
            BotState.start()
            Toast.makeText(
                this,
                "Test completed",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            BotState.stop()
            Toast.makeText(
                this,
                result.message,
                Toast.LENGTH_LONG
            ).show()
        }

        updateStatus()
    }

    private fun updateStatus() {
        statusText.text =
            "Status: ${BotState.currentStatus}"
    }

    private fun refreshConsole() {
        consoleText.text = ErrorConsole.getLogs()
    }

    private fun enableFloatingButton() {

        if (!Settings.canDrawOverlays(this)) {

            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )

            startActivity(intent)

            return
        }

        startService(
            Intent(this, FloatingBotService::class.java)
        )

        Toast.makeText(
            this,
            "Floating N enabled",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun openAccessibilitySettings() {

        startActivity(
            Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        )
    }
}
