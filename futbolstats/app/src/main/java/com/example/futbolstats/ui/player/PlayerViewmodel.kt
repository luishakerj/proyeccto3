package com.example.futbolstats.ui.player

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.futbolstats.data.repository.PlayerRepository
import com.example.futbolstats.data.local.Player
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PlayerViewModel(private val repository: PlayerRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    val players: StateFlow<List<Player>> = repository.players
        .combine(_searchQuery) { players, query ->
            if (query.isBlank()) {
                players
            } else {
                players.filter {
                    it.name.contains(query, ignoreCase = true) ||
                    it.team.contains(query, ignoreCase = true)
                }
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun loadPlayers() {
        viewModelScope.launch {
            repository.refreshPlayers()
        }
    }
}