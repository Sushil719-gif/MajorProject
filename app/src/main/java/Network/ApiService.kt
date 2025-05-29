package Network



import MODELS.QuestionRequest
import MODELS.QuestionResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("ask")
    suspend fun askQuestion(@Body request: QuestionRequest): Response<QuestionResponse>

    @GET("health")
    suspend fun healthCheck(): Response<Map<String, Any>>
}