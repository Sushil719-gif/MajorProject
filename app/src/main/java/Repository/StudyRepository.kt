package Repository

import MODELS.QuestionRequest
import MODELS.QuestionResponse
import Network.ApiClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.util.Log
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class StudyRepository {
    private val apiService = ApiClient.apiService

    suspend fun askQuestion(question: String): Result<QuestionResponse> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("StudyRepository", "Asking question: $question")
                val response = apiService.askQuestion(QuestionRequest(question))
                Log.d("StudyRepository", "Response code: ${response.code()}")

                if (response.isSuccessful) {
                    response.body()?.let {
                        Log.d("StudyRepository", "Success: Got answer")
                        Result.success(it)
                    } ?: Result.failure(Exception("Empty response body"))
                } else {
                    val errorMsg = "API Error: ${response.code()} - ${response.message()}"
                    Log.e("StudyRepository", errorMsg)
                    Result.failure(Exception(errorMsg))
                }
            } catch (e: ConnectException) {
                Log.e("StudyRepository", "Connection refused", e)
                Result.failure(Exception("Cannot connect to server. Is it running?"))
            } catch (e: SocketTimeoutException) {
                Log.e("StudyRepository", "Request timeout", e)
                Result.failure(Exception("Request timeout. Server is slow to respond."))
            } catch (e: UnknownHostException) {
                Log.e("StudyRepository", "Unknown host", e)
                Result.failure(Exception("Cannot resolve server address"))
            } catch (e: Exception) {
                Log.e("StudyRepository", "Network error", e)
                Result.failure(Exception("Network Error: ${e.message}"))
            }
        }
    }

    suspend fun checkHealth(): Result<Boolean> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d("StudyRepository", "Checking health...")
                val response = apiService.healthCheck()
                Log.d("StudyRepository", "Health check response: ${response.code()}")

                if (response.isSuccessful) {
                    Log.d("StudyRepository", "Health check successful")
                    Result.success(true)
                } else {
                    Log.e("StudyRepository", "Health check failed: ${response.code()}")
                    Result.success(false)
                }
            } catch (e: ConnectException) {
                Log.e("StudyRepository", "Health check - Connection refused", e)
                Result.failure(Exception("Cannot connect to server"))
            } catch (e: Exception) {
                Log.e("StudyRepository", "Health check failed", e)
                Result.failure(e)
            }
        }
    }
}