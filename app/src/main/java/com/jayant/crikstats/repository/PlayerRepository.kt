package com.jayant.crikstats.repository

import com.jayant.crikstats.data.PlayerDto

interface PlayerRepository {
    suspend fun fetchPlayer(): PlayerDto
}