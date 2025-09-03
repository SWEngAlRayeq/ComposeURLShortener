package app.url_shortener.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.url_shortener.domain.usecase.ShortenUrlUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UrlShortenerUiState(
    val inputUrl: String = "",
    val shortUrl: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class UrlShortenerViewModel @Inject constructor(
    private val shortenUrlUseCase: ShortenUrlUseCase
) : ViewModel() {

    private val _ui = MutableStateFlow(UrlShortenerUiState())
    val ui: StateFlow<UrlShortenerUiState> = _ui

    fun updateInput(newUrl: String) {
        _ui.value = _ui.value.copy(inputUrl = newUrl)
    }

    fun shortenUrl() {
        val url = _ui.value.inputUrl
        if (url.isBlank()) return

        viewModelScope.launch {
            _ui.value = _ui.value.copy(isLoading = true)

//            try {
                val shortUrl = shortenUrlUseCase(url)
                _ui.value = _ui.value.copy(
                    shortUrl = shortUrl,
                    isLoading = false
                )
//            } catch (e: Exception) {
//                _ui.value = _ui.value.copy(
//                    error = e.message,
//                    isLoading = false
//                )
//            }
        }
    }
}