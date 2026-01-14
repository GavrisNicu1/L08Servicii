package com.example.mp3player

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log

class TimerService : Service() {

    private val handler = Handler(Looper.getMainLooper())
    private var seconds = 0
    private val runnable = object : Runnable {
        override fun run() {
            seconds++
            Log.d("TimerService", "Elapsed time: $seconds seconds")
            handler.postDelayed(this, 1000)
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("TimerService", "Service started")
        handler.post(runnable)
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("TimerService", "Service stopped")
        handler.removeCallbacks(runnable)
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
