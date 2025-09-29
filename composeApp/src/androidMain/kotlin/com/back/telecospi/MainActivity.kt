package com.back.telecospi

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import android.content.Intent
import android.os.Build


class MainActivity : ComponentActivity() {

    private lateinit var requestManageOwnCallsPermissionLauncher: ActivityResultLauncher<String>
    private lateinit var requestContactsPermissionLauncher: ActivityResultLauncher<String>
    private lateinit var requestCallLogPermissionLauncher: ActivityResultLauncher<String>
    private lateinit var requestPhoneStatePermissionLauncher: ActivityResultLauncher<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(Intent(this, PhoneMonitorService::class.java))
        } else {
            startService(Intent(this, PhoneMonitorService::class.java))
        }

        // 연락처 권한 요청 런처 초기화
        requestContactsPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                Toast.makeText(this, "연락처 권한 허용됨", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "연락처 권한 거부됨", Toast.LENGTH_SHORT).show()
            }
        }

        // 통화기록 권한 요청 런처 초기화
        requestCallLogPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                Toast.makeText(this, "통화 기록 권한 허용됨", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "통화 기록 권한 거부됨", Toast.LENGTH_SHORT).show()
            }
        }

        // 전화 상태 권한 요청 런처 초기화
        requestPhoneStatePermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                Toast.makeText(this, "전화 상태 권한 허용됨", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "전화 상태 권한 거부됨", Toast.LENGTH_SHORT).show()
            }
        }

        requestManageOwnCallsPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                Toast.makeText(this, "전화 관리 권한 허용됨", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "전화 관리 권한 거부됨", Toast.LENGTH_SHORT).show()
            }
        }

        // 앱 시작할 때 권한 체크
        checkContactsPermission()
        checkCallLogPermission()
        checkPhoneStatePermission()
        checkManageOwnCallsPermission()

        // Compose UI 설정
        setContent {
            App(onRequestPermission = {
                checkContactsPermission()
                checkCallLogPermission()
                checkPhoneStatePermission()
                checkManageOwnCallsPermission()
            })
        }
    }

    // 연락처 권한 체크
    private fun checkContactsPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_CONTACTS
            ) == PackageManager.PERMISSION_GRANTED -> {
                Toast.makeText(this, "이미 연락처 권한 있음", Toast.LENGTH_SHORT).show()
            }
            shouldShowRequestPermissionRationale(Manifest.permission.READ_CONTACTS) -> {
                Toast.makeText(this, "연락처 권한이 필요합니다.", Toast.LENGTH_LONG).show()
                requestContactsPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
            }
            else -> {
                requestContactsPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
            }
        }
    }

    private fun checkManageOwnCallsPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.MANAGE_OWN_CALLS
            ) == PackageManager.PERMISSION_GRANTED -> {
                Toast.makeText(this, "이미 전화 관리 권한 있음", Toast.LENGTH_SHORT).show()
            }
            shouldShowRequestPermissionRationale(Manifest.permission.MANAGE_OWN_CALLS) -> {
                Toast.makeText(this, "전화 관리 권한이 필요합니다.", Toast.LENGTH_LONG).show()
                requestManageOwnCallsPermissionLauncher.launch(Manifest.permission.MANAGE_OWN_CALLS)
            }
            else -> {
                requestManageOwnCallsPermissionLauncher.launch(Manifest.permission.MANAGE_OWN_CALLS)
            }
        }
    }

    // 통화 기록 권한 체크
    private fun checkCallLogPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_CALL_LOG
            ) == PackageManager.PERMISSION_GRANTED -> {
                Toast.makeText(this, "이미 통화 기록 권한 있음", Toast.LENGTH_SHORT).show()
            }
            shouldShowRequestPermissionRationale(Manifest.permission.READ_CALL_LOG) -> {
                Toast.makeText(this, "통화 기록 권한이 필요합니다.", Toast.LENGTH_LONG).show()
                requestCallLogPermissionLauncher.launch(Manifest.permission.READ_CALL_LOG)
            }
            else -> {
                requestCallLogPermissionLauncher.launch(Manifest.permission.READ_CALL_LOG)
            }
        }
    }

    // 전화 상태 권한 체크
    private fun checkPhoneStatePermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_PHONE_STATE
            ) == PackageManager.PERMISSION_GRANTED -> {
                Toast.makeText(this, "이미 전화 상태 권한 있음", Toast.LENGTH_SHORT).show()
            }
            shouldShowRequestPermissionRationale(Manifest.permission.READ_PHONE_STATE) -> {
                Toast.makeText(this, "전화 상태 권한이 필요합니다.", Toast.LENGTH_LONG).show()
                requestPhoneStatePermissionLauncher.launch(Manifest.permission.READ_PHONE_STATE)
            }
            else -> {
                requestPhoneStatePermissionLauncher.launch(Manifest.permission.READ_PHONE_STATE)
            }
        }
    }
}
