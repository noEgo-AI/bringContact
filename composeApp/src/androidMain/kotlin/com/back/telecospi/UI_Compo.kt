package ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.text.drawText

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import kotlin.math.*



object CustomUI{

    val BackgroundGreen = Color(0xFFF1F8E9)   // 연한 배경 그린
    val BeeYellow = Color(0xFFE5E3D4)         // 꿀벌 노랑
    val ForestGreen = Color(0xFF56C596)       // 자연색 그린
    val AccentBlue = Color(0xFF6C9A8B)        // 강조용 블루
    val deepNavy = Color(0xFF1E3A5F)



    @Composable
    fun ResponsiveButton(onClick: () -> Unit,
                         label: String, h: Dp = 50.dp,
                         w: Dp = 50.dp, ishere: Boolean? = true, color: Color = Color.White,
                         ele: Boolean = true, iconsize: Dp = 36.dp) {


        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(backgroundColor = color, contentColor = Color.Gray),
            elevation = if (ele) null else ButtonDefaults.elevation(),
            modifier = Modifier
                .widthIn(w)
                .height(h)
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    label,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }


    @Composable
    fun CustomText(text: String,mdpd: Int = 16, fontSize: Int = 16, textAlign: TextAlign = TextAlign.Center) {


        Text(
            text = text,                                     // ✅ [필수] 표시할 텍스트 문자열
            modifier = Modifier.padding(mdpd.dp),              // ⭕ [선택] 위치, 여백 등 조정 (레이아웃 제어 시 거의 필수 수준)
            fontSize = fontSize.sp,                                // ⭕ [선택] 텍스트 크기 지정 (기본값 있음)
            fontWeight = FontWeight.Bold,                    // ⭕ [선택] 텍스트 굵기 설정
            color = Color.Black,                             // ⭕ [선택] 텍스트 색상 설정
            textAlign = textAlign,                           // ⭕ [선택] 정렬 방식 (Column 등과 함께 사용 시 주로 설정)
            maxLines = 1,                                    // ⭕ [선택] 최대 줄 수 제한
            overflow = TextOverflow.Ellipsis,                // ⭕ [선택] 넘치는 텍스트 처리 방식 설정
            lineHeight = 24.sp,                              // ⭕ [선택] 줄 간격 설정 (가독성 향상)
            letterSpacing = 0.5.sp,                          // ⭕ [선택] 글자 간 간격 설정
//            fontStyle = FontStyle.Italic,                    // ⭕ [선택] 이탤릭 등 기울임 효과
//            textDecoration = TextDecoration.Underline,       // ⭕ [선택] 밑줄, 취소선 등
//            onTextLayout = { layoutResult -> },              // ⭕ [선택] 텍스트 레이아웃 결과 콜백
            softWrap = true,                                 // ⭕ [선택] 자동 줄바꿈 여부 (기본 true)
            fontFamily = FontFamily.Monospace                // ⭕ [선택] 폰트 종류 설정
        )

    }


    @Composable
    fun InsectLifeCycleSlider(
        currentStage: Int,
        onStageSelected: (Int) -> Unit,
        modifier: Modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
    ) {
        val stages = listOf("알", "애벌레", "번데기", "성충")

        // 스크롤 상태 기억
        val listState = rememberLazyListState()

        // 현재 선택된 항목으로 스크롤 애니메이션
        LaunchedEffect(currentStage) {
            listState.animateScrollToItem(currentStage)
        }

        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            LazyRow(
                state = listState,
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically,
                contentPadding = PaddingValues(horizontal = 32.dp)
            ) {
                itemsIndexed(stages) { index, stage ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { onStageSelected(index) }
                            .padding(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(if (index == currentStage) 24.dp else 16.dp)
                                .background(
                                    color = if (index == currentStage) Color(0xFF2196F3) else Color.Gray,
                                    shape = CircleShape
                                )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stage,
                            fontSize = 16.sp,
                            fontWeight = if (index == currentStage) FontWeight.Bold else FontWeight.Normal,
                            color = if (index == currentStage) Color(0xFF2196F3) else Color.DarkGray
                        )
                    }
                }
            }
        }
    }






    // 클릭 가능한 버튼 컴포넌트
    @Composable
    fun CustomButton(text: String, onClick: () -> Unit) {
        Button(onClick = onClick, modifier = Modifier.padding(8.dp)) {
            Text(text)
        }
    }

    // 사용자 입력을 받는 텍스트 필드 컴포넌트
    @Composable
    fun CustomTextField(value: String, onValueChange: (String) -> Unit) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )
    }

    // 체크박스 컴포넌트 - Boolean 값 기반 선택 UI
    @Composable
    fun CustomCheckbox(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.padding(8.dp)
        )
    }

    // 이미지 표시용 컴포넌트
//    @Composable
//    fun CustomImage(resourceId: String, contentDescription: String?) {
//        // painterResource는 Android/Desktop에서만 기본적으로 작동함
//        // iOS: Compose-Resources 또는 KMP-NativeInterop을 통해 별도 처리 필요
//        // Web: Compose Web은 아직 이미지 리소스 로딩 4기능이 제한됨 (HTML interop 필요)
//        val painter = painterResource(resourceId)
//        Image(
//            painter = painter,
//            contentDescription = contentDescription,
//            modifier = Modifier.size(120.dp),
//            contentScale = ContentScale.Crop
//        )
//    }

    // Row: 수평 배치 레이아웃
    @Composable
    fun CustomRow(content: @Composable RowScope.() -> Unit) {
        Row(modifier = Modifier.fillMaxWidth().padding(8.dp), content = content)
    }

    // Column: 수직 배치 레이아웃
    @Composable
    fun CustomColumn(content: @Composable ColumnScope.() -> Unit) {
        Column(modifier = Modifier.fillMaxSize().padding(8.dp), content = content)
    }

    // Box: 겹쳐서 배치하거나 가운데 정렬할 때 사용
    @Composable
    fun CustomBox(content: @Composable BoxScope.() -> Unit) {
        Box(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            contentAlignment = Alignment.Center,
            content = content
        )
    }

    // 슬라이더: 값 조정 UI 컴포넌트
    @Composable
    fun CustomSlider(value: Float, onValueChange: (Float) -> Unit) {
        Slider(value = value, onValueChange = onValueChange, modifier = Modifier.padding(8.dp))
    }

    // 다이얼로그: 팝업형 사용자 인터랙션
    @Composable
    fun CustomDialog(show: Boolean, onDismiss: () -> Unit, content: @Composable () -> Unit) {
        if (show) {
            AlertDialog(
                onDismissRequest = onDismiss,
                title = { Text("Dialog") },
                text = content,
                confirmButton = {
                    Button(onClick = onDismiss) {
                        Text("OK")
                    }
                }
            )
        }
    }

    // 카드 UI: 배경과 그림자 효과 포함된 컨테이너
    @Composable
    fun CustomCard(content: @Composable ColumnScope.() -> Unit) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            elevation = 4.dp
        ) {
            Column(modifier = Modifier.padding(8.dp), content = content)
        }
    }

}

// 텍스트를 표시하는 기본 컴포넌트

/*
[iOS에서의 확장 방안]
- 현재 JetBrains Compose Multiplatform은 iOS 지원이 beta 상태이므로 일부 기능은 expect/actual로 분리 필요
- 리소스 이미지 사용: `NSBundle.mainBundle().pathForResource` 등 네이티브 API interop 필요
- ViewController에서 ComposeView 사용하여 iOS UI에 포함 가능

[Web에서의 확장 방안]
- Compose Web은 HTML 기반 UI를 Kotlin DSL로 구성하며 일부 컴포넌트 제한 있음
- 이미지 로딩, 파일 리소스 등은 JS interop 또는 웹 경로 기반 처리 필요
- 기존 Composable 구조는 재사용 가능하나 일부 Modifier나 API는 차이 존재
*/
