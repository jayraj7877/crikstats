package com.jayant.crikstats.persentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jayant.crikstats.data.PlayerDto

@Composable
fun HomeScreen (viewModel: HomeViewModel = hiltViewModel(),downloadAndLaunchFeature : (PlayerDto?) -> Unit) {
    val playerStats by viewModel.playerStats.collectAsState(null)

    LaunchedEffect(Unit) {
        viewModel.fetchPlayersData()
    }

    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { downloadAndLaunchFeature(playerStats) }) {
            Text("Download Player Stats Module")
        }
    }
}