package com.example.geologyappgui.components.mineralcomponents

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.geologyappgui.models.Mineral
import com.example.geologyappgui.services.MineralService

@Composable
fun MineralList(minerals: List<Mineral>, onDelete: (Mineral) -> Unit) {
    if (minerals.isEmpty()) {
        Text("No minerals available", style = MaterialTheme.typography.bodyMedium)
    } else {
        minerals.forEach { mineral ->
            MineralCard(mineral = mineral, onDelete = onDelete)
        }

        Text(
            text = "Total minerals: ${MineralService.getAll().size}",
            style = MaterialTheme.typography.bodyMedium
        )

    }
}
