package services

import models.Mineral

/**
 * Service class for managing minerals.
 * Handles CRUD operations, filtering, and sorting of mineral data.
 */
object MineralService {

    // Internal storage of minerals
    private val minerals = mutableListOf<Mineral>()

    /**
     * Adds a new mineral to the list.
     * Prompts the user for input and validates fields.
     */
    fun addMineralFromUserInput() {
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

    fun addMineral(mineral: Mineral): Boolean {
        // check if the name of the mineral already exists
        if (searchMineralByName(mineral.name)) {
            println("This mineral '${mineral.name}' already exists.'")
            return false
        }

        minerals.add(mineral)
        println("Mineral '${mineral.name}' added successfully!")
        return true
    }

    /**
     * Updates a mineral selected by the user.
     */
    fun updateMineral() {
        if (minerals.isEmpty()) {
            println("No minerals found. Nothing to update!")
            return
        }

        println("\n----- Update Mineral -----")
        listMinerals()

        print("Choose a mineral number to update: ")
        val index = readlnOrNull()?.toIntOrNull()?.minus(1)

        if (index == null || index !in minerals.indices) {
            println("Invalid selection!")
            return
        }
        val selected = minerals[index]

        println("What do you want to update?")
        println("1. Name")
        println("2. Luster")
        println("3. Color")
        println("4. Hardness")
        println("5. Fracture")
        print("Please enter a number from the options above: ")
        when (readlnOrNull()?.trim()) {
            "1" -> {
                println("Enter a new name: ")
                val newName = readlnOrNull() ?: return
                minerals[index] = selected.copy(name = newName)
            }

            "2" -> {
                println("Enter new luster: ")
                val newLuster = readlnOrNull() ?: return
                minerals[index] = selected.copy(luster = newLuster)
            }

            "3" -> {
                println("Enter new color: ")
                val newColor = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return
                minerals[index] = selected.copy(color = newColor)
            }

            "4" -> {
                println("Enter new hardness (1.0 to 10.0): ")
                val newHardness = readlnOrNull()?.toDoubleOrNull()
                if (newHardness != null && newHardness in 1.0..10.0) {
                    minerals[index] = selected.copy(hardness = newHardness)
                } else {
                    println("Invalid hardness!")
                }

            }

            "5" -> {
                println("Enter new fracture: ")
                val newFracture = readlnOrNull() ?: return
                minerals[index] = selected.copy(fracture = newFracture)
            }

            else -> println("Invalid selection!")
        }

        println("Mineral '${minerals[index].name}' updated successfully!")

    }

    /**
     * Deletes a mineral from the list.
     */
    fun deleteMineral() {
        // TODO
    }

    /**
     * Lists all minerals.
     */
    fun listMinerals() {
        // TODO
    }

    /**
     * Sorts minerals alphabetically by name.
     */
    fun sortMineralsByName() {
        // TODO
    }

    /**
     * Filters minerals based on user input (name, color, hardness, fracture).
     */
    fun filterMinerals() {
        // TODO
    }

    /**
     * Searches for a mineral by name and displays its information.
     */
    fun searchMineralByName(mineralName: String): Boolean {
        for (mineral in minerals) {
            if (mineral.name.equals(mineralName, ignoreCase = true)) {
                return true
            }
        }

        return false
    }

    /**
     * Returns the internal list of minerals (read-only).
     */
    fun getAll(): List<Mineral> = minerals
}
