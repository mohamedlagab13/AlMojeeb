package com.example.almojeeb

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.view.ViewGroup
import android.graphics.Color

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)
        val sharedUri: Uri? = intent.getParcelableExtra(Intent.EXTRA_STREAM)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            setBackgroundColor(Color.WHITE)
        }
        val title = TextView(this).apply {
            text = "المجيب الذكي"
            textSize = 26f
            setTextColor(Color.rgb(25, 55, 95))
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = when {
                !sharedText.isNullOrBlank() -> "تم استلام نص للمراجعة:\n$sharedText"
                sharedUri != null -> "تم استلام صورة. يمكن إضافة OCR وتحليلها في مرحلة لاحقة."
                else -> "مساعد دراسي للشرح والتدريب وحل الأسئلة المسموح بها."
            }
            textSize = 17f
            setTextColor(Color.DKGRAY)
            setPadding(0, 28, 0, 28)
        }
        val permissionButton = Button(this).apply {
            text = "تفعيل النافذة العائمة"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION))
                } else {
                    startService(Intent(this@MainActivity, FloatingService::class.java))
                }
            }
        }
        val closeButton = Button(this).apply {
            text = "إغلاق النافذة العائمة"
            setOnClickListener { stopService(Intent(this@MainActivity, FloatingService::class.java)) }
        }
        root.addView(title, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(info)
        root.addView(permissionButton)
        root.addView(closeButton)
        setContentView(root)
    }
}
