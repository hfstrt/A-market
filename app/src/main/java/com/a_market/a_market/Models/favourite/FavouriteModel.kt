package com.a_market.a_market.Models.favourite

import com.google.firebase.Timestamp

data class FavouritModel(
    val uid: String,
    val ItemUid: String,
    val addTime:Timestamp
)