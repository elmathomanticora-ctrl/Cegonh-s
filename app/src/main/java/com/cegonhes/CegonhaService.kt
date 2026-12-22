package com.cegonhes

import android.app.*
import android.content.Intent
import android.graphics.PixelFormat
import android.view.*
import android.widget.TextView
import android.widget.Toast

class CegonhaService : Service() {
    private var icone: TextView? = null

    override fun onBind(intent: Intent?) = null

    override fun onCreate() {
        super.onCreate()
        getSystemService(NotificationManager::class.java).createNotificationChannel(
            NotificationChannel("c", "Cegonhês", NotificationManager.IMPORTANCE_LOW))
        startForeground(1, Notification.Builder(this, "c")
            .setContentTitle("Cegonhês ligado")
            .setSmallIcon(android.R.drawable.ic_btn_speak_now).build())

        val wm = getSystemService(WindowManager::class.java)
        val p = WindowManager.LayoutParams(-2, -2,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT)
        val v = TextView(this).apply { text = "🐦"; textSize = 48f }
        var x = 0f; var y = 0f; var px = 0; var py = 0
        v.setOnTouchListener { _, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> { x = e.rawX; y = e.rawY; px = p.x; py = p.y }
                MotionEvent.ACTION_MOVE -> {
                    p.x = px + (e.rawX - x).toInt()
                    p.y = py + (e.rawY - y).toInt()
                    wm.updateViewLayout(v, p)
                }
                MotionEvent.ACTION_UP ->
                    if (Math.abs(e.rawX - x) < 10 && Math.abs(e.rawY - y) < 10)
                        Toast.makeText(this, "Oi, sou o Cegonhês!", Toast.LENGTH_SHORT).show()
            }
            true
        }
        wm.addView(v, p)
        icone = v
    }

    override fun onDestroy() {
        icone?.let { getSystemService(WindowManager::class.java).removeView(it) }
        super.onDestroy()
    }
}
