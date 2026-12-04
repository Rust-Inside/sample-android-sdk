# Kotlin / Android SDK

[한국어](README.ko.md)

Use `canReport` to check the viewer and author IDs from the feed locally. Call `report` to submit the report and receive a receipt. The server checks the same Rust rule against its database.

## Install

With JDK 17+, add the release repository to Gradle and the dependency to your app module.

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

## Report a post

```kotlin
val api = DefaultApi(origin, authenticatedHttpClient)
if (api.canReport(viewerId, authorId)) {
    val receipt = api.report(ReportRequest(targetId = id, reason = ReportReason.SPAM))
}
```

## Run the example

Set `SAMPLE_API_TOKEN` to the running server’s token. The example uses `http://127.0.0.1:8080` by default. Set `SAMPLE_API_ORIGIN` to use another server.

```sh
cd example
./gradlew run
```

In an Android app, declare the internet permission and run HTTP calls off the main thread. An emulator reaches the host at `10.0.2.2`.

The attachment example uses the upload endpoints on the server’s main branch. Set `SAMPLE_ATTACHMENT` to an absolute file path for the CLI to check the server policy and attach the file after reporting.

[Example](https://github.com/Rust-Inside/sample-android-sdk/blob/main/example/src/main/kotlin/ReportExample.kt) · [GitHub Release](https://github.com/Rust-Inside/sample-android-sdk/releases/tag/v0.4.0) · [Run the server](https://github.com/Rust-Inside/sample-server-sdk)
