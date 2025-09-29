# Telecospi

- 기간(2025-04-26~2025-04-28)
- Compose Multiplatform으로 구축된 Kotlin Multiplatform 프로젝트입니다. Android를 대상으로 합니다.
- 내 휴대폰의 연락처 내역들을 가져오는 프로그램입니다.

## 프로젝트 구조

```
telecospi/
├── composeApp/           # 메인 애플리케이션 모듈
│   └── src/
│       ├── androidMain/  # Android 전용 코드
│       └── commonMain/   # 플랫폼 간 공유 코드
├── build.gradle.kts      # 루트 빌드 설정
└── settings.gradle.kts   # 프로젝트 설정
```

## 주요 기능

- **Kotlin Multiplatform**: 플랫폼 간 비즈니스 로직 공유
- **Compose Multiplatform**: 현대적인 선언형 UI 프레임워크
- **Android 타겟**: 현재 Android 플랫폼을 대상으로 함
- **연락처 접근**: 휴대폰의 연락처 정보를 가져오는 기능

## 주요 의존성

- Compose Multiplatform (UI)
- AndroidX Lifecycle 컴포넌트
- OkHttp (네트워킹)
- Material Design 컴포넌트

## 시작하기

### 필수 요구사항

- Android Studio 또는 IntelliJ IDEA
- JDK 11 이상
- Android SDK

### 빌드 및 실행

1. 저장소를 클론합니다
2. Android Studio에서 프로젝트를 엽니다
3. Gradle 파일을 동기화합니다
4. Android 기기 또는 에뮬레이터에서 앱을 실행합니다

```bash
./gradlew :composeApp:assembleDebug
```

## 설정 정보

- **패키지명**: `com.back.telecospi`
- **최소 SDK**: `libs.versions.toml`에서 정의됨
- **타겟 SDK**: `libs.versions.toml`에서 정의됨
- **컴파일 SDK**: `libs.versions.toml`에서 정의됨

## 개발 가이드

이 프로젝트는 표준 Kotlin Multiplatform 구조를 따릅니다:

- **`commonMain`**: 모든 타겟에서 실행되는 플랫폼 독립적 코드
- **`androidMain`**: Android 전용 구현 및 의존성

## 더 알아보기

- [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
- [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/)