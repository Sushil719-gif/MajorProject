package MODELS


data class QuestionRequest(
    val question: String
)

data class QuestionResponse(
    val answer: String,
    val sources: List<String> = emptyList(),
    val success: Boolean = true
)