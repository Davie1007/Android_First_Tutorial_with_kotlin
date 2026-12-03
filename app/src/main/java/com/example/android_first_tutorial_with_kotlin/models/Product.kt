package com.example.android_first_tutorial_with_kotlin.models

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageRes: Int
)