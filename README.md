# Kotlin / Android SDK

[한국어](README.ko.md)

This Kotlin client uses OkHttp to call the Rust API.

## Installation

With JDK 17, run this from the repository root to download the library for the example’s Gradle composite build.

```sh
bash example/prepare.sh
```

## Shared report rule

The Kotlin/JVM example loads the host Rust library with JNA on macOS or Linux. Both the app and the server use that function to reject self-reports.

```kotlin
if (policy.report_can_report(viewerId, authorId).toInt() != 0) {
    val receipt = api.report(ReportRequest(targetId = id, reason = ReportReason.SPAM))
}
```

For Android devices, bundle the .so for each device ABI, declare INTERNET and make SDK calls off the main thread. Use `10.0.2.2` for the host on an emulator, with HTTPS or debug-only cleartext access.

## Run the example

Clone [sample-rust-core](https://github.com/Rust-Inside/sample-rust-core) next to this repository and run its main branch. Install rustup. Set the same `SAMPLE_API_TOKEN` in the example shell. `SAMPLE_API_ORIGIN` defaults to `http://127.0.0.1:8080`.

```sh
bash ../sample-rust-core/scripts/build-policy.sh native example/vendor
cd example
bash vendor/sample-rust-core-android/gradlew run
```

[Example source](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [v0.3.0 release](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.3.0) · [MIT](LICENSE)
