package com.jayant.crikstats

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.android.play.core.splitinstall.SplitInstallManager
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory
import com.google.android.play.core.splitinstall.SplitInstallRequest
import com.google.android.play.core.splitinstall.SplitInstallSessionState
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus
import com.jayant.crikstats.data.PlayerDto
import com.jayant.crikstats.persentation.home.HomeScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint // optional for activity-level injection if needed
class MainActivity : ComponentActivity() {
    private lateinit var splitInstallManager: SplitInstallManager
    private val moduleName = "feature_player" // must match dynamic module name in Gradle
    private var playerDto: PlayerDto? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        splitInstallManager = SplitInstallManagerFactory.create(this)

        setContent {
            HomeScreen{
                playerDto = it

                it?.let {
                    downloadAndLaunchFeature(it)
                }
            }
        }
    }

    private fun downloadAndLaunchFeature(playerDto: PlayerDto) {
        if (splitInstallManager.installedModules.contains(moduleName)) {
            launchFeatureActivity(playerDto)
            return
        }

        val request = SplitInstallRequest.newBuilder()
            .addModule(moduleName)
            .build()

        splitInstallManager.startInstall(request)
            .addOnSuccessListener { sessionId ->
            }
            .addOnFailureListener { ex ->
                Toast.makeText(this, "Download failed: ${ex.message}", Toast.LENGTH_LONG).show()
            }

        // Optional: register a listener to track progress & completion
        val listener = SplitInstallStateUpdatedListener { state ->
            if (state.moduleNames().contains(moduleName)) {
                when (state.status()) {
                    SplitInstallSessionStatus.INSTALLED -> {
                        // installed = ready to launch
                        Toast.makeText(this, "Installed", Toast.LENGTH_LONG).show()
                        playerDto.let { launchFeatureActivity(it)
                            splitInstallManager.unregisterListener(this@MainActivity::onStateUpdated)

                        }
                    }

                    SplitInstallSessionStatus.DOWNLOADING -> {
                        // you can show progress: state.bytesDownloaded() / state.totalBytesToDownload()


                    }

                    SplitInstallSessionStatus.FAILED -> {
                        Toast.makeText(
                            this,
                            "Install failed: ${state.errorCode()}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }
        splitInstallManager.registerListener(listener)
    }

    private fun onStateUpdated(state: SplitInstallSessionState) {
        // required if using method ref registration above, but here we used lambda so keep for completeness
    }

    private fun launchFeatureActivity(playerDto: PlayerDto) {
        try {
            val clazz = Class.forName("com.jayant.feature_player.PlayerStatsActivity")
            val intent = Intent(this, clazz)
            intent.putExtra("playerStats", playerDto)
            startActivity(intent)
        } catch (e: ClassNotFoundException) {
            Toast.makeText(this, "Feature activity not found", Toast.LENGTH_SHORT).show()
        }
    }
}
