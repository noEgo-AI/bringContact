package com.back.telecospi

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import telecospi.composeapp.generated.resources.Res
import telecospi.composeapp.generated.resources.compose_multiplatform
import ui.components.CustomUI
import android.content.Context
import android.provider.ContactsContract
import androidx.compose.ui.platform.LocalContext

import android.provider.CallLog
import android.widget.Toast
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material.TextField


enum class Screen {
    Option, Contact, Recent, ADDRESS
}

@Composable
@Preview
fun App(onRequestPermission: () -> Unit) {
    var currentScreen by remember { mutableStateOf(Screen.Option) }

    MaterialTheme {
        when (currentScreen) {
            Screen.Option -> OptionScreen (
                onNavigate = { screen -> currentScreen = screen  },
                onRequestPermission = onRequestPermission
            )
            Screen.Contact -> ContactScreen(
                onNavigate = { screen -> currentScreen = screen }
            )
            Screen.Recent -> RecentScreen(
                onNavigate = { screen -> currentScreen = screen }
            )
            Screen.ADDRESS -> AddressScreen(
                onNavigate = { screen -> currentScreen = screen },
                context = LocalContext.current
            )

        }
    }
}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun OptionScreen(onNavigate: (Screen) -> Unit, onRequestPermission: () -> Unit) {
    var showContent by remember { mutableStateOf(false) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        var isHeight = maxHeight
        var isWide = maxWidth
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 70.dp), // 아래 버튼 영역 확보
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Button(
                onClick = { onRequestPermission() } // 버튼 클릭 시 권한 요청
            ) {
                Text(text = "연락처 권한 요청")
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly

        ) {
            toolbarUpside(onClick = listOf(
                { onNavigate(Screen.Option) },
                { onNavigate(Screen.Contact) },
                { onNavigate(Screen.Recent) },
                { onNavigate(Screen.ADDRESS) }

                ), isHeight, isWide, booleanArrayOf(true, true, true, true))
        }
    }


}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun AddressScreen(onNavigate: (Screen) -> Unit, context : Context) {
    var ip by remember { mutableStateOf(ConfigManager.getServerIp()) }
    var port by remember { mutableStateOf(ConfigManager.getServerPort().toString()) }
    val scope = rememberCoroutineScope()


    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        var isHeight = maxHeight
        var isWide = maxWidth
        Column(modifier = Modifier.padding(16.dp)) {
            Text("서버 IP:")
            TextField(
                value = ip,
                onValueChange = { ip = it },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("서버 포트:")
            TextField(
                value = port,
                onValueChange = { port = it },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                val portInt = port.toIntOrNull() ?: 0
                if (portInt in 1..65535 && ip.isNotBlank()) {
                    ConfigManager.save(context, ip, portInt)
                    Toast.makeText(context, "설정이 저장되었습니다", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "올바른 값을 입력하세요", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text("저장")
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly

        ) {
            toolbarUpside(onClick = listOf(
                { onNavigate(Screen.Option) },
                { onNavigate(Screen.Contact) },
                { onNavigate(Screen.Recent) },
                { onNavigate(Screen.ADDRESS) }

            ), isHeight, isWide, booleanArrayOf(true, true, true, true))
        }
    }

}


@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun ContactScreen(onNavigate: (Screen) -> Unit) {
    var showContent by remember { mutableStateOf(false) }

    val context = LocalContext.current  // 여기 추가!! Compose에서는 LocalContext.current를 써야 함
    val contacts = remember { loadContacts(context) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        var isHeight = maxHeight
        var isWide = maxWidth
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 70.dp), // 아래 버튼 영역 확보
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text("연락처입니다.")

            LazyColumn {
                items(contacts.size) { index ->
                    val (name, number) = contacts[index]
                    Text(text = "$name: $number", modifier = Modifier.padding(8.dp))
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly

        ) {
            toolbarUpside(onClick = listOf(
                { onNavigate(Screen.Option) },
                { onNavigate(Screen.Contact) },
                { onNavigate(Screen.Recent) },
                { onNavigate(Screen.ADDRESS) }

            ), isHeight, isWide, booleanArrayOf(true, true, true, true))
        }

    }


}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun RecentScreen(onNavigate: (Screen) -> Unit) {
    var showContent by remember { mutableStateOf(false) }

    val context = LocalContext.current  // 여기 추가!! Compose에서는 LocalContext.current를 써야 함
    val recent = remember { loadRecentCalls(context) }
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        var isHeight = maxHeight
        var isWide = maxWidth
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 70.dp), // 아래 버튼 영역 확보
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text("최근입니다.")

            LazyColumn {
                items(recent.size) { index ->
                    val (number, type, date, duration) = recent[index]
                    Text(text = "$number: $type: $date: $duration", modifier = Modifier.padding(8.dp))
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly

        ) {
            toolbarUpside(onClick = listOf(
                { onNavigate(Screen.Option) },
                { onNavigate(Screen.Contact) },
                { onNavigate(Screen.Recent) },
                { onNavigate(Screen.ADDRESS) }

            ), isHeight, isWide, booleanArrayOf(true, true, true, true))
        }
    }

}

@Composable
fun toolbarUpside(onClick: List<() -> Unit>, h: Dp, w: Dp, b: BooleanArray){
    CustomUI.ResponsiveButton(onClick[0], "옵션", h/10, w/10, b[0])
    CustomUI.ResponsiveButton(onClick[1], "연락처", h/10, w/10, b[1])
    CustomUI.ResponsiveButton(onClick[2], "전화수신여부", h/10, w/10, b[2])
    CustomUI.ResponsiveButton(onClick[3], "address 설정", h/10, w/10, b[3])
}

fun loadContacts(context: Context): List<Pair<String, String>> {
    val contacts = mutableListOf<Pair<String, String>>()
    val contentResolver = context.contentResolver

    val cursor = contentResolver.query(
        ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
        arrayOf(
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER
        ),
        null,
        null,
        null
    )

    cursor?.use {
        val nameIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
        val numberIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)

        while (it.moveToNext()) {
            val name = it.getString(nameIndex) ?: "이름 없음"
            val number = it.getString(numberIndex) ?: "번호 없음"
            contacts.add(name to number)
        }
    }

    return contacts
}

fun loadRecentCalls(context: Context): List<RecentCall> {
    val recentCalls = mutableListOf<RecentCall>()
    val contentResolver = context.contentResolver

    val cursor = contentResolver.query(
        CallLog.Calls.CONTENT_URI,
        arrayOf(
            CallLog.Calls.NUMBER,
            CallLog.Calls.TYPE,
            CallLog.Calls.DATE,
            CallLog.Calls.DURATION
        ),
        null,
        null,
        CallLog.Calls.DATE + " DESC" // 최근 기록부터 정렬
    )

    cursor?.use {
        val numberIndex = it.getColumnIndex(CallLog.Calls.NUMBER)
        val typeIndex = it.getColumnIndex(CallLog.Calls.TYPE)
        val dateIndex = it.getColumnIndex(CallLog.Calls.DATE)
        val durationIndex = it.getColumnIndex(CallLog.Calls.DURATION)

        while (it.moveToNext()) {
            val number = it.getString(numberIndex) ?: "번호 없음"
            val type = it.getInt(typeIndex)
            val date = it.getLong(dateIndex)
            val duration = it.getLong(durationIndex)

            recentCalls.add(
                RecentCall(
                    number = number,
                    type = type,
                    date = date,
                    duration = duration
                )
            )
        }
    }

    return recentCalls
}
