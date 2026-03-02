package com.example.futbolstats.ui.player

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.futbolstats.data.local.Player

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerScreen(viewModel: PlayerViewModel) {
    val players by viewModel.players.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    var selectedFilter by remember { mutableStateOf("Todos") }

    val filteredPlayers = remember(players, selectedFilter) {
        if (selectedFilter == "Todos") players
        else players.filter { it.team.equals(selectedFilter, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ficha Técnica de Cracks", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Buscar crack...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                shape = MaterialTheme.shapes.medium
            )
            
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(selected = selectedFilter == "Todos", onClick = { selectedFilter = "Todos" }, label = { Text("Todos") })
                FilterChip(selected = selectedFilter == "Argentina", onClick = { selectedFilter = "Argentina" }, label = { Text("🇦🇷 ARG") })
                FilterChip(selected = selectedFilter == "Brasil", onClick = { selectedFilter = "Brasil" }, label = { Text("🇧🇷 BRA") })
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredPlayers) { player ->
                    PlayerItem(player = player)
                }
            }
        }
    }
}

@Composable
fun PlayerItem(player: Player) {
    var expanded by remember { mutableStateOf(false) }
    val teamColor = when (player.team.lowercase()) {
        "argentina" -> Color(0xFF74ACDF)
        "brasil" -> Color(0xFFFEDD00)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(player.imageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = player.name,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentScale = ContentScale.Crop
                )
                
                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(text = player.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(text = player.position, style = MaterialTheme.typography.bodyMedium, color = teamColor, fontWeight = FontWeight.SemiBold)
                    Text(text = player.team, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp)
                    
                    Text("Estadísticas y Perfil", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    
                    Spacer(modifier = Modifier.height(8.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(Modifier.fillMaxWidth()) {
                            StatItem("⚽ Goles", player.goals.toString(), Modifier.weight(1f))
                            StatItem("👟 Asistencias", player.assists.toString(), Modifier.weight(1f))
                        }
                        Row(Modifier.fillMaxWidth()) {
                            StatItem("🏟️ Partidos", player.matches.toString(), Modifier.weight(1f))
                            StatItem("🎂 Edad", "${player.age} años", Modifier.weight(1f))
                        }
                        Row(Modifier.fillMaxWidth()) {
                            StatItem("📏 Altura", player.height, Modifier.weight(1f))
                            StatItem("⚖️ Peso", player.weight, Modifier.weight(1f))
                        }
                        Row(Modifier.fillMaxWidth()) {
                            StatItem("🦶 Pie hábil", player.preferredFoot, Modifier.weight(1f))
                            StatItem("🏆 Títulos", player.titles.toString(), Modifier.weight(1f))
                        }
                        Row(Modifier.fillMaxWidth()) {
                            StatItem("🟨 Amarillas", player.yellowCards.toString(), Modifier.weight(1f))
                            StatItem("🟥 Rojas", player.redCards.toString(), Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatItem(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
        Text(text = value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
    }
}
