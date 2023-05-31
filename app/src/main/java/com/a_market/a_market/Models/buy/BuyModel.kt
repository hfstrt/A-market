package com.a_market.a_market.adapter.buy

import com.google.firebase.Timestamp

data class BuyModel(
    val uid: String,
    val itemUid: String,
    var quantity: Double,
    var totalPrice: Double,
    var savingCash: Double,
    var buyingTime: Timestamp
)
