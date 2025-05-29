package ViewModels

import Repository.StudyRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.util.Log

data class StudyUiState(
    val isLoading: Boolean = false,
    val answer: String = "",
    val error: String? = null,
    val sources: List<String> = emptyList(),
    val isConnected: Boolean = false
)

class StudyViewModel : ViewModel() {
    private val repository = StudyRepository()

    // Fixed: Remove asterisks - they should be underscores
    private val _uiState = MutableStateFlow(StudyUiState())
    val uiState: StateFlow<StudyUiState> = _uiState.asStateFlow()

    init {
        checkConnection()
    }

    fun askQuestion(question: String) {
        if (question.isBlank()) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                answer = ""
            )

            repository.askQuestion(question)
                .onSuccess { response ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        answer = response.answer,
                        sources = response.sources
                    )
                }
                .onFailure { exception ->
                    Log.e("StudyViewModel", "Ask question failed", exception)
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Unknown error occurred"
                    )
                }
        }
    }

    fun checkConnection() {
        viewModelScope.launch {
            Log.d("StudyViewModel", "Checking connection...")
            repository.checkHealth()
                .onSuccess { isHealthy ->
                    Log.d("StudyViewModel", "Connection successful: $isHealthy")
                    _uiState.value = _uiState.value.copy(isConnected = true)
                }
                .onFailure { exception ->
                    Log.e("StudyViewModel", "Connection failed", exception)
                    _uiState.value = _uiState.value.copy(isConnected = false)
                }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun clearAnswer() {
        _uiState.value = _uiState.value.copy(answer = "", sources = emptyList())
    }
}