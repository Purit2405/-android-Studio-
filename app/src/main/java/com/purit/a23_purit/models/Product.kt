package com.purit.a23_purit.models

import java.io.Serializable

data class Product(
    val name: String,
    val price: String,
    val imageResId: Int
) : Serializable
