package com.a_market.a_market.Models

data class ShopModel(
    val uid: String,
    val title: String,
    val seeAll: Boolean,
    val type: String,
    val list: List<ProductModel>
)
