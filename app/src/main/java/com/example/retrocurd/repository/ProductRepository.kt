package com.example.retrocurd.repository

import com.example.retrocurd.database.RetrofitInstance
import com.example.retrocurd.model.CreateProductRequest
import com.example.retrocurd.model.Product
import com.example.retrocurd.model.ProductResponse
import com.example.retrocurd.model.UpdateProductRequest
import retrofit2.Response

class ProductRepository {

    suspend fun getProducts(): Response<ProductResponse> {
        return RetrofitInstance.api.getProduct()
    }
    suspend fun getProductById(id:Int): Response<Product> {
        return RetrofitInstance.api.getProductById(id)
    }
    suspend fun updateProduct(id: Int, updateProduct: UpdateProductRequest): Response<Product> {
        return RetrofitInstance.api.updateProduct(id, updateProduct)
    }
    suspend fun deleteProduct(id: Int): Response<Product> {
        return RetrofitInstance.api.deleteProduct(id)
    }
    suspend fun createProduct(productRequest: CreateProductRequest): Response<Product> {
        return RetrofitInstance.api.createProduct(productRequest)
    }
}