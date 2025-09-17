package com.example.geologyappgui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.geologyappgui.components.mineralcomponents.MineralList
import com.example.geologyappgui.components.mineralcomponents.SearchBar
import com.example.geologyappgui.services.MineralService

/**
 * The main screen of the app that displays minerals and allows filtering and deleting.
 *
 * This screen contains:
 * - A search bar with a dropdown filter
 * - A list of minerals dynamically updated from MineralService
 * - Delete functionality to remove minerals from the list
 */
@Composable
fun MineralScreen() {
    // Dropdown menu selected option
    var selectedField by remember { mutableStateOf("All fields") }

    // Controls whether the dropdown menu is open or closed
    var expanded by remember { mutableStateOf(false) }

    // Current text entered in the search field
    var searchQuery by remember { mutableStateOf("") }

    // State holding all minerals from the MineralService
    // 'remember' keeps the state during recompositions
    var minerals by remember { mutableStateOf(MineralService.getAll()) }

    // Filter the minerals based on the search query and selected field
    val displayedMinerals = if (searchQuery.isBlank()) {
        minerals
    } else {
        // Use MineralService to filter by the chosen field and query
        MineralService.filterMinerals(selectedField, searchQuery)
    }

    // Layout of the screen
    Column(modifier = Modifier.padding(16.dp)) {
        // The search bar with dropdown and text input
        SearchBar(
            selectedField = selectedField,
            onFieldChange = { selectedField = it },
            expanded = expanded,
            onExpandedChange = { expanded = it },
            searchQuery = searchQuery,
            onQueryChange = { searchQuery = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // List of minerals displayed below the search bar
        MineralList(
            minerals = displayedMinerals,
            onDelete = { mineral ->
                // Delete the selected mineral
                MineralService.deleteMineral(mineral)

                // Refresh the state with the updated list so the UI updates
                minerals = MineralService.getAll()
            }
        )
    }
}
