plugins {
    kotlin("jvm") version "2.2.20"
    application
}

repositories { mavenCentral() }
dependencies {
    implementation("dev.rustinside:sample-rust-core-android:0.3.0")
    implementation("com.squareup.okhttp3:okhttp:5.1.0")
    implementation("net.java.dev.jna:jna:5.17.0")
    implementation("org.json:json:20250517")
}
application { mainClass.set("ReportExampleKt") }
