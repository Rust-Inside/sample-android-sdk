plugins {
    kotlin("jvm") version "2.2.20"
    application
}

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
    implementation("org.json:json:20250517")
}
application { mainClass.set("ReportExampleKt") }
