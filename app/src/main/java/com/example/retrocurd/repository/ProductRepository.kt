package com.example.retrocurd.repository

import com.example.retrocurd.api.ProductApi
import com.example.retrocurd.model.CreateProductRequest
import com.example.retrocurd.model.Product
import com.example.retrocurd.model.ProductResponse
import com.example.retrocurd.model.UpdateProductRequest
import retrofit2.Response
import javax.inject.Inject

class ProductRepository @Inject constructor(private val api: ProductApi){

    suspend fun getProducts(): Response<ProductResponse> {
        return api.getProduct()
    }
    suspend fun getProductById(id:Int): Response<Product> {
        return api.getProductById(id)
    }
    suspend fun updateProduct(id: Int, updateProduct: UpdateProductRequest): Response<Product> {
        return api.updateProduct(id, updateProduct)
    }
    suspend fun deleteProduct(id: Int): Response<Product> {
        return api.deleteProduct(id)
    }
    suspend fun createProduct(productRequest: CreateProductRequest): Response<Product> {
        return api.createProduct(productRequest)
    }
}
