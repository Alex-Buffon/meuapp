package com.example.caxiastemturismo.data

import androidx.annotation.DrawableRes

data class Establishment(
    val name: String,
    val description: String,
    val address: String,
    val phone: String,
    val website: String? = null,
    val whatsapp: String? = null,
    val region: Region,
    @DrawableRes val images: List<Int>
)

