package com.example.geologyappgui.components.mineralcomponents

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.geologyappgui.models.Mineral
import com.example.geologyappgui.services.MineralService

/**
 * Displays a list of minerals or a fallback message if no minerals exist.
 *
 * @param minerals A list of Mineral objects to display.
 * @param onDelete Callback triggered when the delete button for a mineral is pressed.
 */
@Composable
fun MineralList(minerals: List<Mineral>, onDelete: (Mineral) -> Unit) {
    if (minerals.isEmpty()) {
        // Message shown when there are no minerals in the list
        Text("No minerals available", style = MaterialTheme.typography.bodyMedium)
    } else {
        // Loop through the minerals and display each one in its own card
        minerals.forEach { mineral ->
            MineralCard(mineral = mineral, onDelete = onDelete)
        }

        // Display the total number of minerals at the bottom
        Text(
            text = "Total minerals: ${MineralService.getAll().size}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
