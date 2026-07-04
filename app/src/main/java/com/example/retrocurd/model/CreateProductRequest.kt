package com.example.retrocurd.model

data class CreateProductRequest(
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
)
