package com.back.telecospi

data class RecentCall(
    val number: String,
    val type: Int,
    val date: Long,
    val duration: Long
)