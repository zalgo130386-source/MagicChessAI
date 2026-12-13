package com.magicchess.ai

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 50, 30, 30)

        val title = TextView(this)
        title.text = "MAGICCHESS AI"
        title.textSize = 26f
        layout.addView(title)

        val info = TextView(this)
        info.text = "Локальный AI-контроллер. Версия 0.1"
        layout.addView(info)

        val button = Button(this)
        button.text = "Настройки управления"
        button.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
        layout.addView(button)
        setContentView(layout)
    }
}
