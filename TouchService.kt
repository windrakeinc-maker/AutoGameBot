package com.autogamebot

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

class TouchService : AccessibilityService() {
    
    // This function is required by Android but we can leave it empty for now
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
    }

    // This function is required if the system interrupts our app
    override fun onInterrupt() {
    }

    // This is the custom function we will use to tap the screen
    fun tapScreen(x: Float, y: Float) {
        val path = Path()
        path.moveTo(x, y)
        
        // Simulates a quick tap lasting 50 milliseconds
        val stroke = GestureDescription.StrokeDescription(path, 0, 50)
        val gesture = GestureDescription.Builder().addStroke(stroke).build()
        
        dispatchGesture(gesture, null, null)
    }
}