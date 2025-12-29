package com.example.db_task6.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.db_task6.data.ImageModel
import com.example.db_task6.data.ImageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UiState(
    val photos: List<ImageModel> = emptyList(),
    val page: Int = 1,
    val input: String = "",
    val isLoading: Boolean = false,
)

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    private val repository = ImageRepository()

    fun onInputChanged(newText: String) {
        _uiState.update { it.copy(input = newText) }
    }

    fun onSearchClicked() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, page = 1) }

            val images = repository.getImages(uiState.value.input, uiState.value.page)

            _uiState.update {
                it.copy(
                    photos = images,
                    isLoading = false,
                )
            }
        }
    }

    fun loadNewPage() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val images = repository.getImages(uiState.value.input, uiState.value.page)
            _uiState.update {
                it.copy(
                    photos = it.photos + images,
                    page = it.page + 1,
                    isLoading = false,
                )
            }
        }
    }
}
