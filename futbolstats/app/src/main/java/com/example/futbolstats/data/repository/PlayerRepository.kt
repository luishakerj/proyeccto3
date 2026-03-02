package com.example.futbolstats.data.repository

import com.example.futbolstats.data.local.Player
import com.example.futbolstats.data.local.PlayerDao
import com.example.futbolstats.data.remote.ApiService
import kotlinx.coroutines.flow.Flow

class PlayerRepository(
    private val api: ApiService,
    private val dao: PlayerDao
) {

    val players: Flow<List<Player>> = dao.getAllPlayers()

    suspend fun refreshPlayers() {
        try {
            val response = api.getPlayers()
            if (response.isSuccessful) {
                response.body()?.let {
                    dao.insertPlayers(it)
                }
            }
        } catch (e: Exception) {
            // Manejar error de red
        }
    }
}