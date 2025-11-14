package com.jayant.feature_player

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.os.BundleCompat.getParcelable
import com.jayant.crikstats.data.PlayerDto

class PlayerStatsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val playerStats: PlayerDto? = intent.getParcelableExtra("playerStats")
        setContent {

           playerStats?.let {
                ShowPlayerStats(it)
            }
        }


    }
}


@Composable
fun ShowPlayerStats(playerStats: PlayerDto) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Text("Player: ${playerStats.name}\nStats: ${playerStats.average} \nMatches: ${playerStats.matches}")

    }
}