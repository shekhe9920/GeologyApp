package com.example.geologyappgui.components.mineralcomponents

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * A reusable search bar component with:
 * - A dropdown menu to select which field to search by (e.g., Name, Color, Fracture).
 * - A text field for entering the search query.
 *
 * @param selectedField The currently selected field from the dropdown menu.
 * @param onFieldChange Callback when the user selects a different field.
 * @param expanded Boolean indicating if the dropdown menu is open.
 * @param onExpandedChange Callback to toggle the dropdown menu open/closed.
 * @param searchQuery Current value of the search text field.
 * @param onQueryChange Callback when the text in the search field changes.
 */
@Composable
fun SearchBar(
    selectedField: String,
    onFieldChange: (String) -> Unit,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    searchQuery: String,
    onQueryChange: (String) -> Unit
) {
    Column {
        // Row contains the "Search by" label and the dropdown selector
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Search by: ")
            Spacer(modifier = Modifier.width(8.dp)) // Small gap between label and button

            Box {
                // Button shows the currently selected filter option
                Button(onClick = { onExpandedChange(true) }) {
                    Text(selectedField)
                }

                // Dropdown menu with available filter fields
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { onExpandedChange(false) } // Close menu when clicked outside
                ) {
                    listOf("Name", "Color", "Fracture").forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                // Update the selected field and close the dropdown
                                onFieldChange(option)
                                onExpandedChange(false)
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp)) // Space between dropdown and search field

        // Text field where the user can type their search query
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onQueryChange, // Triggered whenever text changes
            label = { Text("Search for mineral") },
            leadingIcon = {
                // Adds a search icon at the start of the text field
                Icon(Icons.Default.Search, contentDescription = "Search icon")
            },
            modifier = Modifier.fillMaxWidth() // Makes the search field span full width
        )
    }
}
