package com.example.wisatamalangbatu.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class TempatWisata(
    val namaTempat: String,
    val gambarTempat: Int,
    val deskripsiTempat: String,
    val hargaTempat: Int,
    val lokasiTempat: String,
    val latTempat:Double,
    val longTempat:Double,
):Parcelable