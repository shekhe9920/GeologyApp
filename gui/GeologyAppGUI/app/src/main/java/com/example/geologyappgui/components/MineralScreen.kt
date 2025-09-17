package com.example.geologyappgui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.geologyappgui.components.mineralcomponents.MineralList
import com.example.geologyappgui.components.mineralcomponents.SearchBar
import com.example.geologyappgui.models.Mineral
import com.example.geologyappgui.services.MineralService


@Composable
fun MineralScreen() {
    var selectedField by remember { mutableStateOf("All fields") }
    var expanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    // get all minerals from MineralService
    var minerals by remember { mutableStateOf(MineralService.getAll()) }


    // filtering based on search
    val displayedMinerals = if (searchQuery.isBlank()) {
        minerals
    } else {
        MineralService.filterMinerals(selectedField, searchQuery)
    }

    Column(modifier = Modifier.padding(16.dp)) {
        SearchBar(
            selectedField = selectedField,
            onFieldChange = { selectedField = it },
            expanded = expanded,
            onExpandedChange = { expanded = it },
            searchQuery = searchQuery,
            onQueryChange = { searchQuery = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        MineralList(
            minerals = displayedMinerals,
            onDelete = { mineral ->
                MineralService.deleteMineral(mineral)
                minerals = MineralService.getAll()
            }
        )
    }
}

