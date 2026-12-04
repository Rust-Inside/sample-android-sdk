# Kotlin / Android SDK

[English](README.md)

Kotlin에서 OkHttp로 Rust API를 호출합니다.

## 설치

JDK 17을 설치하고 저장소 루트에서 실행하세요. 예제는 내려받은 라이브러리를 Gradle 복합 빌드로 연결합니다.

```sh
bash example/prepare.sh
```

## 앱과 서버의 신고 규칙

Kotlin/JVM 예제는 macOS·Linux에서 JNA로 해당 OS용 Rust 라이브러리를 불러옵니다. 앱과 서버는 같은 Rust 함수로 본인 글 신고를 막습니다.

```kotlin
if (policy.report_can_report(viewerId, authorId).toInt() != 0) {
    val receipt = api.report(ReportRequest(targetId = id, reason = ReportReason.SPAM))
}
```

Android 기기에 적용할 때는 대상 ABI용 .so를 앱에 포함하고 INTERNET 권한을 선언하세요. SDK 호출은 백그라운드에서 실행하세요. 에뮬레이터의 호스트 주소는 `10.0.2.2`입니다. HTTPS를 쓰거나 디버그 빌드에서 로컬 HTTP를 허용하세요.

## 실행 예제

이 저장소 옆에 [sample-rust-core](https://github.com/Rust-Inside/sample-rust-core/blob/main/README.ko.md)의 main을 받아 실행하세요. rustup이 필요합니다. 예제 셸에도 서버와 같은 `SAMPLE_API_TOKEN`을 설정합니다. `SAMPLE_API_ORIGIN` 기본값은 `http://127.0.0.1:8080`입니다.

```sh
bash ../sample-rust-core/scripts/build-policy.sh native example/vendor
cd example
bash vendor/sample-rust-core-android/gradlew run
```

[실행 코드](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [v0.3.0 릴리스](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.3.0) · [MIT](LICENSE)
