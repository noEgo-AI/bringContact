package com.back.telecospi

import android.content.Context
import android.util.Log
import java.io.File
import java.util.Properties

object ConfigManager {
    private const val FILE_NAME = "config.ini"
    private const val DEFAULT_IP = "127.0.0.1"
    private const val DEFAULT_PORT = "12345"
    private val props = Properties()

    fun loadOrCreate(context: Context) {
        val file = File(context.filesDir, FILE_NAME)
        if (!file.exists()) {
            save(context, DEFAULT_IP, DEFAULT_PORT.toInt())
        }
        props.load(file.inputStream())
    }


    fun save(context: Context, ip: String, port: Int) {
        props.setProperty("server_ip", ip)
        props.setProperty("server_port", port.toString())
        val file = File(context.filesDir, FILE_NAME)
        props.store(file.outputStream(), null)

        Log.d("hello", "ip : $ip  port : $port")
    }

    fun getServerIp(): String = props.getProperty("server_ip", DEFAULT_IP)
    fun getServerPort(): Int = props.getProperty("server_port", DEFAULT_PORT).toInt()
}
