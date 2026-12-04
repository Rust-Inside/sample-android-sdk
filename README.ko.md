# Kotlin / Android SDK

[English](README.md)

SDK의 `canReport`는 피드에서 받은 사용자·작성자 ID로 Rust 규칙을 실행합니다. `report`는 서버에 신고를 보내고 접수증을 반환합니다.

## 설치

JDK 17 이상에서 Gradle에 아래 저장소를 등록하고 앱 모듈에 의존성을 추가하세요.

```kotlin
repositories {
    mavenCentral()
    ivy {
        url = uri("https://github.com/Rust-Inside/sample-android-sdk/releases/download")
        patternLayout {
            artifact("v[revision]/[artifact]-[revision].[ext]")
        }
        metadataSources { gradleMetadata() }
        content { includeModule("dev.rustinside", "sample-rust-core-android") }
    }
}

dependencies {
    implementation("dev.rustinside:sample-rust-core-android:0.4.0")
}
```

## 신고하기

```kotlin
val api = DefaultApi(origin, authenticatedHttpClient)
if (api.canReport(viewerId, authorId)) {
    val receipt = api.report(ReportRequest(targetId = id, reason = ReportReason.SPAM))
}
```

## 예제 실행

실행 중인 서버와 같은 `SAMPLE_API_TOKEN`을 설정하세요. 기본 주소는 `http://127.0.0.1:8080`이며 `SAMPLE_API_ORIGIN`으로 바꿀 수 있습니다.

```sh
cd example
./gradlew run
```

Android 앱에는 인터넷 권한을 선언하고 HTTP 호출은 백그라운드에서 실행하세요. 에뮬레이터에서 호스트 주소는 `10.0.2.2`입니다.

첨부 예제는 서버 main의 업로드 API를 사용합니다. `SAMPLE_ATTACHMENT`에 파일의 절대 경로를 설정하면 CLI가 신고 후 서버 정책을 읽어 허용되는 파일을 첨부합니다.

[예제 코드](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [GitHub Release](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.4.0) · [서버 실행](https://github.com/Rust-Inside/sample-server-sdk)
