package pe.edu.idat.dsi.ec03_genshin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pe.edu.idat.dsi.ec03_genshin.models.CharacterInfo
import pe.edu.idat.dsi.ec03_genshin.network.RetrofitInstance

class MainViewModel : ViewModel() {

    sealed class UiState {
        object Loading : UiState()
        data class Success(val character: CharacterInfo) : UiState()
        data class Error(val message: String) : UiState()
    }

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    fun loadCharacter(id: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val result = RetrofitInstance.api.getCharacter(id)
                _uiState.value = UiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}