package com.example.coffeeshop.domain.models

data class CoffeData(
    val description: String = "",
    val extra: String = "",
    val picUrl: String? = null,
    val title: String = "",
    val rating: Double? = null,
    val price: Double? = null
)