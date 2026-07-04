package com.example.retrocurd.model

class ProductResponse(val products: List<Product>,
                      val total: Int,
                      val skip: Int,
                      val limit:Int )