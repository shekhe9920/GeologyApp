package com.example.geologyappgui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import com.example.geologyappgui.components.MineralScreen
import com.example.geologyappgui.ui.theme.GeologyAppGUITheme
import com.example.geologyappgui.services.MineralService
import com.example.geologyappgui.models.Mineral

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        MineralService.addMineral(
            Mineral(
                name = "Quartz",
                luster = "Glassy",
                color = "Transparent",
                hardness = 7.0,
                fracture = "Conchoidal"
            )
        )

        MineralService.addMineral(
            Mineral(
                name = "Feldspar",
                luster = "Vitreous",
                color = "White",
                hardness = 6.0,
                fracture = "Uneven"
            )
        )


        setContent {
            GeologyAppGUITheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MineralScreen()
                }
            }
        }
    }
}



