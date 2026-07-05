package com.example.retrocurd.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrocurd.model.ProductResponse
import com.example.retrocurd.repository.ProductRepository
import kotlinx.coroutines.launch

sealed class UiState <out T>{
    object Loading: UiState<Nothing>()
    data class Success<T>(val data:T): UiState<T>()
    data class Error(val message: String): UiState<Nothing>()
}

class ProductListViewModel: ViewModel() {

    private val _resultState = MutableLiveData<UiState<ProductResponse>>()
    val resultState: LiveData<UiState<ProductResponse>> get() = _resultState

    private val repository = ProductRepository()

    fun getProduct() {
        viewModelScope.launch {
            _resultState.value = UiState.Loading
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