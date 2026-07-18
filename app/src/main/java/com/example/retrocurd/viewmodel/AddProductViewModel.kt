package com.example.retrocurd.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrocurd.model.CreateProductRequest
import com.example.retrocurd.model.Product
import com.example.retrocurd.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AddUiState<out T>{
    object Idle : AddUiState<Nothing>()

    object Loading: AddUiState<Nothing>()
    data class Success<T>(val data: T): AddUiState<T>()
    data class Error(val message: String): AddUiState<Nothing>()
}
@HiltViewModel
class AddProductViewModel @Inject constructor(private val repository: ProductRepository) : ViewModel() {
    private val _uiStateForAdd = MutableStateFlow<AddUiState<Product>>(AddUiState.Idle)
    val uiStateForAdd = _uiStateForAdd.asStateFlow()

    fun addProduct(productRequest: CreateProductRequest) {
        viewModelScope.launch {
            _uiStateForAdd.value = AddUiState.Loading
            try {
                val response = repository.createProduct(productRequest = productRequest)
                val body = response.body()
                if (response.isSuccessful && body != null) {
                    _uiStateForAdd.value = AddUiState.Success(body)
                } else {
                    _uiStateForAdd.value = AddUiState.Error("Failed to add product: ${response.message()}")
                }

            } catch (e: Exception) {
                _uiStateForAdd.value = AddUiState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }

//    fun resetState() {
//        _uiStateForAdd.value = null
//    }
}

