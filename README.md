# Kotlin / Android SDK · v0.3.0

[한국어](README.ko.md)

This Kotlin client uses OkHttp to call the Rust API.

## Installation

With JDK 17, run this from the repository root to download the library for the example’s Gradle composite build.

```sh
bash example/prepare.sh
```

## Read a profile and report a post

```kotlin
val api = DefaultApi(origin, http)
val profile = api.getMe()
val receipt = api.report(ReportRequest(targetId = "post-42", reason = ReportReason.SPAM))
```

OkHttp sends the Bearer token. On Android, declare INTERNET and call the SDK off the main thread. The server returns a receipt after saving the report in SQLite. An emulator reaches the host at `10.0.2.2`. Use HTTPS or allow cleartext HTTP in debug builds.

## Run the example

Start the [Rust server](https://github.com/Rust-Inside/sample-rust-core). Set the same `SAMPLE_API_TOKEN` in your shell and run the example from main. `SAMPLE_API_ORIGIN` defaults to `http://127.0.0.1:8080`.

```sh
cd example
bash vendor/sample-rust-core-android/gradlew run
```

[Example source](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [v0.3.0 release](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.3.0) · [MIT](LICENSE)
