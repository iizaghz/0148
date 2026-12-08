package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataTernak(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val jumlah: Int = 0,
    val harga: Double = 0.0
)

@Serializable
data class TernakRequest(
    val nama: String = "",
    val jenis: String = "",
    val jumlah: Int = 0,
    val harga: Double = 0.0
)