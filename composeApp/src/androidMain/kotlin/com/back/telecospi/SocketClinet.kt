package com.back.telecospi

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.Socket

object SocketClient {

//    private const val SERVER_IP = "172.16.7.75"  // 🔥 본인 서버 IP (로컬/퍼블릭)
//    private const val SERVER_PORT = 34567           // 🔥 본인 서버 포트 번호

//    아빠 서버\
//    private const val SERVER_IP = "218.156.206.113"  // 🔥 본인 서버 IP (로컬/퍼블릭)
//    private const val SERVER_PORT = 55502           // 🔥 본인 서버 포트 번호

//    private const val SERVER_IP = "192.168.0.4"  // 🔥 본인 서버 IP (로컬/퍼블릭)
//    private const val SERVER_PORT = 55551           // 🔥 본인 서버 포트 번호

    fun sendPhoneEvent(number: String, status: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val ip = ConfigManager.getServerIp()
                val port = ConfigManager.getServerPort()

                val socket = Socket(ip, port)
                val output = PrintWriter(OutputStreamWriter(socket.getOutputStream()), true)

                val message = "number=$number,status=$status"
                output.println(message)  // 서버로 데이터 전송

                output.flush()
                socket.close()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
