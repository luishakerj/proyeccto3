package com.example.futbolstats.data.remote

import com.example.futbolstats.data.local.Player
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("players")
    suspend fun getPlayers(): Response<List<Player>>
}
