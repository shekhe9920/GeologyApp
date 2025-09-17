package menu

import models.Mineral
import services.MineralService
import services.MineralService.addMineral
import services.MineralService.updateMineralAttribute
import utils.INVALID_SELECTION
import utils.SELECT_OPTION

/**
 * Handles the mineral management menu in the application.
 *
 * Provides functionalities for:
 * - Listing minerals (including filtering and sorting)
 * - Adding new minerals via user input
 * - Updating existing minerals
 * - Deleting minerals
 * - Searching for minerals by name
 *
 * This object communicates with [MineralService] to perform operations.
 */
object MineralMenuHandler {

    /**
     * Displays and handles the mineral management submenu.
     * Includes options for listing, adding, filtering, sorting, and deleting minerals.
     */
    fun mineralMenu() {
        while (true) {
            println("\n===== Mineral MENU =====")
            println("1. List minerals")
            println("2. Add a new mineral")
            println("3. Update a mineral")
            println("4. Remove a mineral")
            println("5. Search for minerals")
            println("0. Return to Main Menu")


            when (readlnOrNull()?.trim()) {
                "0" -> return
                "1" -> listMinerals()
                "2" -> addMineralFromUserInput()
                "3" -> updateMineral()
                "4" -> deleteMineral()
                "5" -> searchForMineral()

                else -> println(INVALID_SELECTION)
            }
        }
    }

    /**
     * Adds a new mineral to the list.
     * Prompts the user for input and validates fields.
     */
    private fun addMineralFromUserInput() {
        println("\n----- Add New Mineral -----")

        println("Enter the name: ")
        val name = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        println("Enter the luster: ")
        val luster = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        println("Enter the color: ")
        val color = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        println("Enter the hardness: (1.0 to 10.0)")
        val hardness = readlnOrNull()?.toDoubleOrNull()
        if (hardness == null || hardness !in 1.0..10.0) {
            println("Hardness must be between 1.0 and 10.0!")
            return
        }

        println("Enter the fracture: ")
        val fracture = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val mineral = Mineral(name, luster, color, hardness, fracture)
        addMineral(mineral)
    }

    /**
     * Displays listing options for minerals:
     * - List all
     * - Filter by attribute
     * - Sort by name
     */
    private fun listMinerals() {
        println("\n----- List Minerals -----")
        println("1. List all minerals")
        println("2. Filter and then list")
        println("3. Sort by nam and then list")
        println(SELECT_OPTION)

        when (readlnOrNull()?.trim()) {
            "1" -> MineralService.listMinerals()
            "2" -> filterMinerals()
            "3" -> MineralService.sortMineralsByName()
        }

    }

    /**
     * Filters minerals by a selected attribute (name, color, hardness, or fracture).
     * Displays only matching minerals.
     */
    fun filterMinerals() {
        if (MineralService.isEmpty()) {
            println("No minerals found. Nothing to list!")
            return
        }

        println("\n----- Filter Minerals -----")
        println("What do you want to filter by?")
        println("1. Name")
        println("2. Color")
        println("3. Hardness")
        println("4. Fracture")
        print(SELECT_OPTION)

        val attribute = when (readlnOrNull()?.trim()) {
            "1" -> "name"
            "2" -> "color"
            "3" -> "hardness"
            "4" -> "fracture"
            else -> {
                println(INVALID_SELECTION)
                return
            }
        }

        println("Enter the $attribute to filter by: ")
        val filter = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return
        val filtered = MineralService.filterMinerals(attribute, filter)

        if (filtered.isEmpty()) {
            println("No minerals matched your filter.")
        } else {
            println("\n--- Filtered Minerals ---")
            filtered.forEachIndexed { index, mineral ->
                println("${index + 1}. Name: ${mineral.name} (color: ${mineral.color}, hardness: ${mineral.hardness})")
            }
        }
    }

    /**
     * Searches for a mineral by its name and displays full details if found.
     */
    private fun searchForMineral() {
        println("\n----- Search for Mineral -----")
        println("Please enter the name if the mineral to search for: ")
        val name = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val mineral = MineralService.searchMineralByName(name)

        if (mineral != null) {
            println("Search results for '${name}': ")
            println("Name: ${mineral.name}, " +
                    "Luster: ${mineral.luster}, " +
                    "Color: ${mineral.color}, " +
                    "Hardness: ${mineral.hardness} " +
                    "Fracture: , " +
                    "Luster: ${mineral.fracture}"
            )
        } else {
            println("Could not find $name")
        }

    }

    /**
     * Allows the user to update a specific attribute of a selected mineral.
     * Displays available minerals, lets user pick one, and apply changes.
     */
    fun updateMineral() {
        val minerals = MineralService.getAll().toMutableList()
        if (minerals.isEmpty()) {
            println("No minerals found. Nothing to update!")
            return
        }

        println("\n----- Update Mineral -----")
        listMinerals()

        print("Choose a mineral number to update: ")
        val index = readlnOrNull()?.toIntOrNull()?.minus(1)

        if (index == null || index !in minerals.indices) {
            println(INVALID_SELECTION)
            return
        }

        val selected = minerals[index]

        println("What do you want to update?")
        println("1. Name")
        println("2. Luster")
        println("3. Color")
        println("4. Hardness")
        println("5. Fracture")
        print(SELECT_OPTION)

        val attribute = when (readlnOrNull()?.trim()) {
            "1" -> "name"
            "2" -> "luster"
            "3" -> "color"
            "4" -> "hardness"
            "5" -> "fracture"
            else -> {
                println(INVALID_SELECTION)
                return
            }
        }

        print("Enter new value for $attribute: ")
        val newValue = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val updated = updateMineralAttribute(selected, attribute, newValue)
        if (updated != null) {
            minerals[index] = updated
            MineralService.setAll(minerals) // saving the updated list back to MineralService
            println("Mineral '${updated.name}' updated successfully!")
        } else {
            println("Failed to update mineral. Check input.")
        }
    }

    /**
     * Deletes a mineral based on its name.
     * Confirms success or failure of the operation.
     */
    fun deleteMineral() {
        if (MineralService.isEmpty()) {
            println("No minerals found. Nothing to delete!")
            return
        }

        println("\n----- Delete Mineral -----")
        print("Enter the name of the mineral to delete: ")
        val name = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val mineral = MineralService.searchMineralByName(name)

        if (mineral != null) {
            val deleted = MineralService.deleteMineral(mineral)

            if (deleted) {
                println("Delete success!")
            } else {
                println("Failed to delete the mineral.")
            }

        } else {
            println("No minerals found. Nothing to delete!")
        }
    }

}