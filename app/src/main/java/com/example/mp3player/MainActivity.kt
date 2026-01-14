package com.example.mp3player

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var mp3Player: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Initializing MediaPlayer only if raw resource exists, 
        // but focusing on Timer Service as requested.
        try {
            mp3Player = MediaPlayer.create(this, R.raw.wii)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun startMusic(view: View) {
        // Start the Timer Service
        val intent = Intent(this, TimerService::class.java)
        startService(intent)

        // Start music if available
        mp3Player?.start()
    }

    fun stopMusic(view: View) {
        // Stop the Timer Service
        val intent = Intent(this, TimerService::class.java)
        stopService(intent)

        // Stop music if available
        mp3Player?.stop()
        mp3Player?.prepare() // Reset to be able to start again
    }
}
