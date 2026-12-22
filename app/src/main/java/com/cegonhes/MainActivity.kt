package com.cegonhes

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.provider.Settings

class MainActivity : Activity() {
    override fun onResume() {
        super.onResume()
        if (Settings.canDrawOverlays(this)) {
            startForegroundService(Intent(this, CegonhaService::class.java))
            finish()
        } else {
            startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")))
        }
    }
}
