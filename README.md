# Kotlin / Android SDK · v0.3.0

[한국어](README.ko.md)

Use this HTTP client to read the signed-in profile and submit a post report. The Rust server saves the report in SQLite and returns a receipt.

## Installation

Download the Kotlin Gradle library below. The example includes it as a composite build and links the HTTP client. Run these commands from this repository with JDK 17.

```sh
bash example/prepare.sh
```

## Read a profile and report a post

```kotlin
val api = DefaultApi(origin, http)
val profile = api.getMe()
val receipt = api.report(ReportRequest(targetId = "post-42", reason = ReportReason.SPAM))
```

The example sets the Bearer header on its own OkHttp client. In Android, add the INTERNET manifest permission and call the synchronous SDK on a background dispatcher. An emulator can reach the host through `10.0.2.2`. For local HTTP, configure debug-only cleartext access or use HTTPS.

## Run the example

Start the [Rust server](https://github.com/Rust-Inside/sample-rust-core), set the same `SAMPLE_API_TOKEN` in the example shell, and run from the default branch of this repository. `SAMPLE_API_ORIGIN` defaults to `http://127.0.0.1:8080`.

```sh
cd example
bash vendor/sample-rust-core-android/gradlew run
```

[Example source](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [v0.3.0 release](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.3.0) · [MIT](LICENSE)
