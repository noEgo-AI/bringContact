package com.back.telecospi

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import android.widget.Toast

class PhoneStateReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)

        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER) ?: "Unknown"

                Toast.makeText(context, "전화가 왔습니다: $incomingNumber", Toast.LENGTH_SHORT).show()
//                NetworkHelper.sendPhoneEventToServer(incomingNumber, "RINGING")

                if (incomingNumber != "Unknown"){
                    SocketClient.sendPhoneEvent(incomingNumber, "RINGING")
                }


                // 여기에 서버로 전송하는 코드도 연결할 수 있음
            }
            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER) ?: "Unknown"
                Toast.makeText(context, "통화 중입니다", Toast.LENGTH_SHORT).show()
//                NetworkHelper.sendPhoneEventToServer("", "OFFHOOK")

                if (incomingNumber != "Unknown"){
                    SocketClient.sendPhoneEvent(incomingNumber, "OFFHOOK")
                }
            }
            TelephonyManager.EXTRA_STATE_IDLE -> {
                val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER) ?: "Unknown"
                Toast.makeText(context, "통화 종료", Toast.LENGTH_SHORT).show()
//                NetworkHelper.sendPhoneEventToServer("", "IDLE")
                if (incomingNumber != "Unknown"){
                    SocketClient.sendPhoneEvent(incomingNumber, "IDLE")
                }
            }

        }
    }
}
