package com.example.simpletimer.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import androidx.annotation.RequiresApi
import com.example.simpletimer.R

class SoundService : Service() {

    private lateinit var player: MediaPlayer
    private val handler = Handler(Looper.getMainLooper())
    private var interval : Long = (5 * 60 * 1000L)

    private val playSoundTask = object : Runnable {
        override fun run() {
            player.start()
            handler.postDelayed(this, interval.toLong())
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val interval = intent?.getLongExtra("interval", interval)
            ?: interval
        setInterval(interval)

        return START_STICKY
    }


    override fun onCreate() {
        super.onCreate()

        // Create notification channel (required for foreground service)
        val channelId = "sound_channel"
        val channel = NotificationChannel(channelId, "Timer Sound", NotificationManager.IMPORTANCE_LOW)
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(channel)

        val notification: Notification = Notification.Builder(this, channelId)
            .setContentTitle("Active Mode Running")
            .setContentText("Playing sound every ${getMinutes()} minutes")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .build()

        startForeground(1, notification)

        player = MediaPlayer.create(this, R.raw.notification_sound)
        handler.post(playSoundTask)
    }

    private fun setInterval(newValue: Long) {
        interval = newValue

        // Restart the handler loop
        handler.removeCallbacks(playSoundTask)
        handler.post(playSoundTask)
    }

    private fun getMinutes() : Double {
        return interval.toDouble() / (60 * 1000)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(playSoundTask)
        player.release()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
