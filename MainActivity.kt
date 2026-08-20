package com.autogamebot

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout

class MainActivity : Activity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // This creates a basic layout with a single button
        val layout = LinearLayout(this)
        val startButton = Button(this)
        startButton.text = "Start Game Bot"
        
        layout.addView(startButton)
        setContentView(layout)
    }
}