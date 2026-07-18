package com.example.retrocurd.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrocurd.model.Product
import com.example.retrocurd.model.UpdateProductRequest
import com.example.retrocurd.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UiStateDetail<out T>{
    object Idle: UiStateDetail<Nothing>()
    object Loading: UiStateDetail<Nothing>()
    data class Success<T>(val data: T): UiStateDetail<T>()
    data class Error(val message: String): UiStateDetail<Nothing>()
}

@HiltViewModel
class ProductDetailViewModel @Inject constructor(private val repository: ProductRepository) : ViewModel() {

    //Get
    private val _productState = MutableStateFlow<UiStateDetail<Product>>(UiStateDetail.Loading)
    val productState = _productState.asStateFlow()

    //update
    private val _updateState = MutableStateFlow<UiStateDetail<Product>>(UiStateDetail.Idle)
    val updateState = _updateState.asStateFlow()

    //Delete
    private val _deleteState = MutableStateFlow<UiStateDetail<Product>>(UiStateDetail.Idle)
    val deleteState = _deleteState.asStateFlow()

    fun getProductById(id: Int) {
        viewModelScope.launch {
            _productState.value = UiStateDetail.Loading
            try {
                val response = repository.getProductById(id)
                if (response.isSuccessful && response.body() != null) {
                    _productState.value = UiStateDetail.Success(response.body()!!)
                } else {
                    _productState.value = UiStateDetail.Error("Failed to fetch product: ${response.message()}")
                }
            } catch (e: Exception) {
                _productState.value = UiStateDetail.Error(e.localizedMessage ?: "An unknown error occurred")
            }
        }
    }

    fun updateProduct(id:Int,updateProductRequest: UpdateProductRequest){
        viewModelScope.launch {
            _updateState.value = UiStateDetail.Loading
            try {
                val response = repository.updateProduct(id,updateProductRequest)
                if (response.isSuccessful && response.body() != null) {
                    _updateState.value = UiStateDetail.Success(response.body()!!)
                } else {
                    _updateState.value = UiStateDetail.Error("Failed to update product: ${response.message()}")
                }
            }catch (e: Exception){
                _updateState.value = UiStateDetail.Error(e.localizedMessage ?: "An unknown error occurred")
            }
        }
    }

    fun deleteProduct(id: Int){
        viewModelScope.launch {
            _deleteState.value = UiStateDetail.Loading
            try {
                val response = repository.deleteProduct(id)
                if (response.isSuccessful&&response.body()!=null){
                    _deleteState.value = UiStateDetail.Success(response.body()!!)
                } else {
                    _deleteState.value = UiStateDetail.Error("Failed to delete product: ${response.message()}")
                }

            }catch (e: Exception){
                _deleteState.value = UiStateDetail.Error(e.localizedMessage ?: "An unknown error occurred")
            }
        }
    }
}
