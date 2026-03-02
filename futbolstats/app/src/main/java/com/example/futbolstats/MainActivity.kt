package com.example.futbolstats

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.futbolstats.data.local.AppDatabase
import com.example.futbolstats.data.local.Player
import com.example.futbolstats.data.remote.RetrofitClient
import com.example.futbolstats.data.repository.PlayerRepository
import com.example.futbolstats.ui.player.PlayerScreen
import com.example.futbolstats.ui.player.PlayerViewModel
import com.example.futbolstats.ui.theme.FutbolstatsTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)
        val repository = PlayerRepository(RetrofitClient.api, database.playerDao())

        val viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PlayerViewModel(repository) as T
            }
        })[PlayerViewModel::class.java]

        lifecycleScope.launch {
            val dao = database.playerDao()
            val players = listOf(
                Player(
                    id = 1, 
                    name = "Lionel Messi", 
                    team = "Argentina",
                    imageUrl = "https://fcb-abj-pre.s3.amazonaws.com/jugadors/555_messi.jpg",
                    goals = 821, 
                    assists = 361, 
                    matches = 1045, 
                    yellowCards = 88, 
                    redCards = 3,
                    age = 36,
                    position = "Delantero", 
                    preferredFoot = "Izquierdo",
                    height = "1.70 m", 
                    weight = "72 kg", 
                    titles = 44
                ),
                Player(
                    id = 2, 
                    name = "Vinícius Júnior", 
                    team = "Brasil",
                    imageUrl = "https://publish-p47754-e237306.adobeaemcloud.com/adobe/dynamicmedia/deliver/dm-aid:349479b4-9345-4229-87c2-965a33116120/foto_vinicius_550x650.jpg",
                    goals = 85, 
                    assists = 74, 
                    matches = 320, 
                    yellowCards = 42, 
                    redCards = 1,
                    age = 23,
                    position = "Extremo Izquierdo", 
                    preferredFoot = "Derecho",
                    height = "1.76 m", 
                    weight = "73 kg", 
                    titles = 10
                ),
                Player(
                    id = 3, 
                    name = "Neymar Jr", 
                    team = "Brasil",
                    imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRkL9B8vPzP6FmK6I9_K6O9L2vQ5M9J9Y_p2w&s",
                    goals = 436, 
                    assists = 248, 
                    matches = 708, 
                    yellowCards = 145, 
                    redCards = 8,
                    age = 32,
                    position = "Extremo / Enganche", 
                    preferredFoot = "Derecho",
                    height = "1.75 m", 
                    weight = "68 kg", 
                    titles = 28
                ),
                Player(
                    id = 4, 
                    name = "Ángel Di María", 
                    team = "Argentina",
                    imageUrl = "https://img.asmedia.epimg.net/resizer/v2/C56SBAJ6OZNCXP2K5I3YDP6YTU.jpg?auth=938f38104576319f6a0044190f845a709761f2518e97a233956428d098197793&smart=true&width=600&height=600",
                    goals = 162, 
                    assists = 253, 
                    matches = 720, 
                    yellowCards = 45, 
                    redCards = 1,
                    age = 36,
                    position = "Extremo", 
                    preferredFoot = "Izquierdo",
                    height = "1.80 m", 
                    weight = "75 kg", 
                    titles = 34
                )
            )
            dao.insertPlayers(players)
        }

        enableEdgeToEdge()
        setContent {
            FutbolstatsTheme {
                PlayerScreen(viewModel = viewModel)
            }
        }
    }
}
