package com.pspproject.android

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private external fun nativeGetStatus(): String

    companion object {
        init {
            System.loadLibrary("psp_android")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }

        val title = TextView(this).apply {
            text = "PSP-PROJECT"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Android port · Stage 1"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 24)
        }

        val status = TextView(this).apply {
            text = "Native bridge loaded. PSP emulation core is not connected yet."
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }

        val checkButton = Button(this).apply {
            text = "Check native bridge"
            setOnClickListener {
                status.text = nativeGetStatus()
            }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)
        root.addView(checkButton)
        setContentView(root)
    }
}
