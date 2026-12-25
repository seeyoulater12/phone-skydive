package com.example.phoneskydive

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Entry point. Explains the plan and sends the user to enable the
 * Accessibility Service and (later) the overlay push-to-talk button.
 */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val label = TextView(this).apply {
            text = "phone-skydive: Talk it taps Android. " +
                "Enable the Accessibility Service, then hold the overlay " +
                "push-to-talk button and speak. Send / pay / delete always " +
                "ask for confirmation first. Banking apps are blocked."
        }
        val enableButton = Button(this).apply {
            text = "Open Accessibility Settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(label)
            addView(enableButton)
        })
    }
}
