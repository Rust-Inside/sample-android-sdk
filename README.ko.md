# Kotlin / Android SDK · v0.3.0

[English](README.md)

Rust 서버에서 내 프로필을 조회하고 게시물을 신고하는 HTTP 클라이언트입니다. 서버가 SQLite에 신고를 저장하면 접수증을 받습니다.

## 설치

아래 명령으로 Kotlin Gradle 라이브러리를 받으세요. 예제는 이를 Gradle 복합 빌드로 연결하고 HTTP 클라이언트를 추가합니다. JDK 17을 준비한 뒤 이 저장소에서 실행하세요.

```sh
bash example/prepare.sh
```

## 프로필 조회와 신고

```kotlin
val api = DefaultApi(origin, http)
val profile = api.getMe()
val receipt = api.report(ReportRequest(targetId = "post-42", reason = ReportReason.SPAM))
```

예제는 전용 OkHttp 클라이언트에 Bearer 헤더를 넣습니다. Android 앱에서는 INTERNET 권한을 선언하고 동기 SDK를 백그라운드 디스패처에서 호출하세요. 에뮬레이터는 `10.0.2.2`로 개발 머신에 접근합니다. 로컬 HTTP에는 디버그 전용 평문 통신 설정이나 HTTPS가 필요합니다.

## 실행 예제

먼저 [Rust 서버](https://github.com/Rust-Inside/sample-rust-core/blob/main/README.ko.md)를 실행하세요. 서버에 설정한 `SAMPLE_API_TOKEN`을 예제 셸에도 설정하고 이 저장소의 기본 브랜치에서 아래 명령을 실행합니다. 주소는 `SAMPLE_API_ORIGIN`으로 바꿀 수 있고 기본값은 `http://127.0.0.1:8080`입니다.

```sh
cd example
bash vendor/sample-rust-core-android/gradlew run
```

[실행 코드](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [v0.3.0 릴리스](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.3.0) · [MIT](LICENSE)
