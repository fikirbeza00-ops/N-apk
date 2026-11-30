
package com.naol.bot

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
import android.view.WindowManager.LayoutParams

class FloatingBotService : Service() {

    private lateinit var windowManager: WindowManager
    private var floatingView: TextView? = null

    override fun onCreate() {
        super.onCreate()

        windowManager =
            getSystemService(WINDOW_SERVICE) as WindowManager

        showFloatingButton()
    }

    private fun showFloatingButton() {

        val button = TextView(this).apply {
            text = "N"
            textSize = 24f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(20, 150, 80))

            setOnClickListener {

                if (BotState.isRunning) {
                    BotState.stop()
                    text = "N"
                } else {
                    BotState.start()
                    text = "●"
                }
            }
        }

        val params = LayoutParams(
            130,
            130,
            LayoutParams.TYPE_APPLICATION_OVERLAY,
            LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity =
            Gravity.TOP or Gravity.START

        params.x = 50
        params.y = 250

        windowManager.addView(button, params)

        floatingView = button
    }

    override fun onDestroy() {
        super.onDestroy()

        floatingView?.let {
            windowManager.removeView(it)
        }

        floatingView = null
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
