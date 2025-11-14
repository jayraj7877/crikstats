package com.jayant.crikstats.persentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jayant.crikstats.data.PlayerDto
import com.jayant.crikstats.repository.PlayerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: PlayerRepository
) : ViewModel() {

    // private mutable flow
    private val _playerStats = MutableSharedFlow<PlayerDto>()
    val playerStats: SharedFlow<PlayerDto> = _playerStats

    fun fetchPlayersData() {
        viewModelScope.launch {
            val player = repository.fetchPlayer()
            _playerStats.emit(player)
        }
    }
}
