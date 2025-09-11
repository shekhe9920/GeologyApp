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

        println("Enter the hardness: (0.0)")
        val hardness = readlnOrNull()?.toDoubleOrNull()
        if (hardness == null || hardness < 0) {
            println("Invalid hardness!")
            return
        }

        println("Enter the fracture: ")
        val fracture = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val mineral = Mineral(name, luster, color, hardness, fracture)
        minerals.add(mineral)

        println("Mineral '${mineral.name}' added successfully!")
    }

    /**
     * Updates a mineral selected by the user.
     */
    fun updateMineral() {
        // TODO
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
    fun searchMineralByName() {
        // TODO
    }

    /**
     * Returns the internal list of minerals (read-only).
     */
    fun getAll(): List<Mineral> = minerals
}
