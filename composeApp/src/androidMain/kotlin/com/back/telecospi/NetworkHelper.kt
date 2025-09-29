package com.back.telecospi

import okhttp3.*
import java.io.IOException

object NetworkHelper {

    private val client = OkHttpClient()

    fun sendPhoneEventToServer(number: String, status: String) {
        val url = "https://your-server.com/phone-event"  // 🔥 여기에 본인 서버 주소 입력!

        val formBody = FormBody.Builder()
            .add("number", number)
            .add("status", status)
            .build()

        val request = Request.Builder()
            .url(url)
            .post(formBody)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                e.printStackTrace()
                println("서버 전송 실패: ${e.message}")
            }

            override fun onResponse(call: Call, response: Response) {
                println("서버 응답: ${response.code}")
                response.close()
            }
        })
    }
}
