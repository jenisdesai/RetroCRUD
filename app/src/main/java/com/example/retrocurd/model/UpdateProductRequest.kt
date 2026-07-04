package com.example.retrocurd.model

data class UpdateProductRequest(
    val title: String,
    val description: String,
    val category: String,
    val price: Double
)