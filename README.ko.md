# Kotlin / Android SDK · v0.3.0

[English](README.md)

Kotlin에서 OkHttp로 Rust API를 호출합니다.

## 설치

JDK 17을 설치하고 저장소 루트에서 실행하세요. 예제는 내려받은 라이브러리를 Gradle 복합 빌드로 연결합니다.

```sh
bash example/prepare.sh
```

## 프로필 조회와 신고

```kotlin
val api = DefaultApi(origin, http)
val profile = api.getMe()
val receipt = api.report(ReportRequest(targetId = "post-42", reason = ReportReason.SPAM))
```

OkHttp가 Bearer 토큰을 보냅니다. 서버는 신고를 SQLite에 저장하고 접수증을 돌려줍니다. Android에서는 INTERNET 권한을 선언하고 SDK를 백그라운드에서 호출하세요. 에뮬레이터에서 개발 PC의 주소는 `10.0.2.2`입니다. HTTPS를 쓰거나 디버그 빌드에서 평문 HTTP를 허용하세요.

## 실행 예제

[Rust 서버](https://github.com/Rust-Inside/sample-rust-core/blob/main/README.ko.md)를 실행하세요. 예제는 main 브랜치에서 서버와 같은 `SAMPLE_API_TOKEN`을 사용합니다. `SAMPLE_API_ORIGIN` 기본값은 `http://127.0.0.1:8080`입니다.

```sh
cd example
bash vendor/sample-rust-core-android/gradlew run
```

[실행 코드](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [v0.3.0 릴리스](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.3.0) · [MIT](LICENSE)
