package com.back.telecospi

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

class PhoneMonitorService : Service() {

    private lateinit var phoneStateReceiver: PhoneStateReceiver

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()

        startForeground(1, createNotification())

        phoneStateReceiver = PhoneStateReceiver()
        val filter = IntentFilter()
        filter.addAction("android.intent.action.PHONE_STATE")
        registerReceiver(phoneStateReceiver, filter)
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(phoneStateReceiver)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // 서비스가 중단돼도 자동 재시작
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val serviceChannel = NotificationChannel(
                "phone_monitor_channel",
                "전화 모니터링 서비스",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(serviceChannel)
        }
    }

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, "phone_monitor_channel")
            .setContentTitle("전화 감시 서비스 실행 중")
            .setContentText("전화 상태를 감지하여 서버로 전송합니다.")
            .setSmallIcon(android.R.drawable.sym_call_incoming) // 시스템 기본 아이콘으로 변경!
            .build()
    }
}
