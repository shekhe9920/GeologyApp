package com.example.geologyappgui.components.mineralcomponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.geologyappgui.models.Mineral

/**
 * Displays the details of a single mineral inside a styled card.
 * Also includes a delete button to remove the mineral.
 *
 * @param mineral The Mineral object to display.
 * @param onDelete Callback triggered when the delete button is pressed.
 */
@Composable
fun MineralCard(mineral: Mineral, onDelete: (Mineral) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Display the mineral's attributes
            Text(text = "Name: ${mineral.name}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Luster: ${mineral.luster}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Color: ${mineral.color}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Hardness: ${mineral.hardness}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Fracture: ${mineral.fracture}", style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(8.dp))

            // Delete button to remove this mineral from the list
            Button(
                onClick = { onDelete(mineral) }, // Triggers callback with this specific mineral
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text("Delete")
            }
        }
    }
}
