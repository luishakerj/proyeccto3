package com.example.futbolstats.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "players")
data class Player(
    @PrimaryKey val id: Int,
    val name: String,
    val team: String,
    val imageUrl: String? = null,
    // 10 Características Estadísticas
    val goals: Int,
    val assists: Int,
    val matches: Int,
    val yellowCards: Int,
    val redCards: Int,
    val age: Int,
    val position: String,
    val preferredFoot: String,
    val height: String,
    val weight: String,
    val titles: Int = 0
)

@Dao
interface PlayerDao {
    @Query("SELECT * FROM players")
    fun getAllPlayers(): Flow<List<Player>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlayers(players: List<Player>)
}
