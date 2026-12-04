import dev.rustinside.sample_rust_coresdk.apis.DefaultApi
import dev.rustinside.sample_rust_coresdk.models.ReportReason
import dev.rustinside.sample_rust_coresdk.models.ReportRequest
import okhttp3.OkHttpClient

fun main() {
    val token = System.getenv("SAMPLE_API_TOKEN")?.takeIf { it.isNotEmpty() } ?: error("Set SAMPLE_API_TOKEN")
    val origin = System.getenv("SAMPLE_API_ORIGIN") ?: "http://127.0.0.1:8080"
    val http = OkHttpClient.Builder().addInterceptor { chain ->
        chain.proceed(chain.request().newBuilder().header("Authorization", "Bearer $token").build())
    }.build()
    val api = DefaultApi(origin, http)
    try {
        val profile = api.getMe()
        val receipt = api.report(ReportRequest(targetId = "post-42", reason = ReportReason.SPAM))
        println("${profile.displayName} · ${receipt.reportId}")
    } finally {
        http.dispatcher.executorService.shutdown()
        http.connectionPool.evictAll()
    }
}
