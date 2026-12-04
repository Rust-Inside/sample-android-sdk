import dev.rustinside.sample_rust_coresdk.apis.DefaultApi
import dev.rustinside.sample_rust_coresdk.models.ReportReason
import dev.rustinside.sample_rust_coresdk.models.ReportRequest
import java.io.File
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

fun main() {
    val token = System.getenv("SAMPLE_API_TOKEN")?.takeIf { it.isNotEmpty() } ?: error("Set SAMPLE_API_TOKEN")
    val origin = System.getenv("SAMPLE_API_ORIGIN") ?: "http://127.0.0.1:8080"
    val http = OkHttpClient.Builder().addInterceptor { chain ->
        chain.proceed(chain.request().newBuilder().header("Authorization", "Bearer $token").build())
    }.build()
    val api = DefaultApi(origin, http)
    try {
        val profile = api.getMe()
        val request = Request.Builder().url("${origin.trimEnd('/')}/v1/report-feed").build()
        val feed = http.newCall(request).execute().use { response ->
            check(response.isSuccessful) { "Feed returned HTTP ${response.code}" }
            JSONObject(response.body.string())
        }
        val posts = feed.getJSONArray("posts")
        for (i in 0 until posts.length()) {
            val post = posts.getJSONObject(i)
            val id = post.getString("id")
            if (!api.canReport(feed.getInt("viewer_id"), post.getInt("author_id"))) {
                println("Skipped $id")
                continue
            }
            val receipt = api.report(ReportRequest(targetId = id, reason = ReportReason.SPAM))
            println("${profile.displayName} · ${receipt.reportId}")
            System.getenv("SAMPLE_ATTACHMENT")?.takeIf { it.isNotEmpty() }?.let { path ->
                val attachment = ReportMediaClient(origin, http).upload(receipt.reportId, File(path))
                println("Attachment $attachment")
            }
        }
    } finally {
        http.dispatcher.executorService.shutdown()
        http.connectionPool.evictAll()
    }
}
