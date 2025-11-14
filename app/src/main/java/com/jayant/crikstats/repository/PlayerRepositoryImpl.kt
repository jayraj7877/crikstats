package com.jayant.crikstats.repository

import com.jayant.crikstats.network.PlayerApi

class PlayerRepositoryImpl(private val api: PlayerApi) : PlayerRepository {
    override suspend fun fetchPlayer() = api.getPlayer()
}