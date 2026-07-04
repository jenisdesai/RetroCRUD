package com.example.retrocurd

import com.example.retrocurd.model.CreateProductRequest
import com.example.retrocurd.model.Product
import com.example.retrocurd.model.ProductResponse
import com.example.retrocurd.model.UpdateProductRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductApi {
    @GET("products")
    suspend fun getProduct(): Response<ProductResponse>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): Response<Product>

    @PUT("products/{id}")
    suspend fun updateProduct(
        @Path("id") id: Int,
        @Body updateProductRequest: UpdateProductRequest
    ): Response<Product>

    @DELETE("products/{id}")
    suspend fun deleteProduct(
        @Path("id")id:Int
    ): Response<Product>

    @POST("products/add")
    suspend fun createProduct(
        @Body createProductRequest: CreateProductRequest
    ): Response<Product>
}

