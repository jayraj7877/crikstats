package com.jayant.crikstats.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PlayerDto(val name: String, val matches: Int, val average: Double): Parcelable