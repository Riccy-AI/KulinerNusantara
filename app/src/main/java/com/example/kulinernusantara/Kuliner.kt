package com.example.kulinernusantara
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Kuliner(
    val name: String,
    val description: String,
    val detail: String,
    val photo: Int
) : Parcelable