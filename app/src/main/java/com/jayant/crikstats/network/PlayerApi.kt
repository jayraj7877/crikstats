package com.jayant.crikstats.network

import com.jayant.crikstats.data.PlayerDto
import retrofit2.http.GET

// If your mock server returns JSON at /player, use @GET("player")
interface PlayerApi {
    @GET("55ec3e2a10b82347843b")
    suspend fun getPlayer(): PlayerDto
}