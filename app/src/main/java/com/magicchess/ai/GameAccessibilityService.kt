package com.magicchess.ai

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.util.Log

class GameAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        Log.d("MagicChessAI", "Game event: ${event?.eventType}")
    }

    override fun onInterrupt() {}
}
