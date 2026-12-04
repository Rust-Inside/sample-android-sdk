import java.io.File
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import org.json.JSONArray
import org.json.JSONObject

class ReportMediaClient(origin: String, private val http: OkHttpClient) {
    private val base = origin.toHttpUrl()
    data class Policy(val extensions: List<String>, val maxBytes: Long)

    fun policy(): Policy {
        val url = base.newBuilder().addPathSegments("v1/upload-policy").build()
        val json = execute(Request.Builder().url(url).build())
        fun items(array: JSONArray) = List(array.length()) { array.getString(it) }
        return Policy(items(json.getJSONArray("image_extensions")) + items(json.getJSONArray("video_extensions")),
            json.getLong("max_bytes"))
    }

    fun upload(reportId: String, file: File): String {
        val rules = policy()
        require(file.extension.lowercase() in rules.extensions) { "Unsupported file extension" }
        require(file.length() <= rules.maxBytes) { "File too large" }
        val url = base.newBuilder().addPathSegments("v1/reports").addPathSegment(reportId)
            .addPathSegment("attachments").addQueryParameter("filename", file.name).build()
        val body = file.asRequestBody("application/octet-stream".toMediaType())
        return execute(Request.Builder().url(url).post(body).build()).getString("attachment_id")
    }

    private fun execute(request: Request): JSONObject = http.newCall(request).execute().use { response ->
        check(response.isSuccessful) { "Media request returned HTTP ${response.code}" }
        JSONObject(response.body.string())
    }
}
