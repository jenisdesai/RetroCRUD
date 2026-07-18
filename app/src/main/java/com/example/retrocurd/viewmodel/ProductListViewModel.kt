package com.example.retrocurd.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrocurd.model.ProductResponse
import com.example.retrocurd.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UiState <out T>{
    object Loading: UiState<Nothing>()
    data class Success<T>(val data:T): UiState<T>()
    data class Error(val message: String): UiState<Nothing>()
}

@HiltViewModel
class ProductListViewModel @Inject constructor(private val repository: ProductRepository) : ViewModel() {

    private val _resultState = MutableStateFlow<UiState<ProductResponse>>(UiState.Loading)
    val resultState = _resultState.asStateFlow()


    fun getProduct() {
        viewModelScope.launch {
            try {
                val data = repository.getProducts()
                if (data.isSuccessful && data.body() != null) {
                    _resultState.value = UiState.Success(data.body()!!)
                } else {
                    _resultState.value = UiState.Error(
                        "HTTP ${data.code()} : ${data.message()}"
                    )
                }
            } catch (e: Exception) {
                _resultState.value = UiState.Error(
                    e.message ?: "Something went wrong"
                )
                Log.d("API_ERROR", e.message.toString())
            }
        }
    }
}
