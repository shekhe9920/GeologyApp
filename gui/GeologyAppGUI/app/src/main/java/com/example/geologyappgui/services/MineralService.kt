package com.example.geologyappgui.services

import com.example.geologyappgui.models.Mineral

/**
 * Service class for managing minerals.
 * Handles CRUD operations, filtering, and sorting of mineral data.
 */
object MineralService {

    // Internal storage of minerals
    private val minerals = mutableListOf<Mineral>()


    /**
     * Adds a new mineral to the list if it does not already exist.
     *
     * @param mineral The mineral to be added.
     * @return True if the mineral was added, false if it already exists.
     */
    fun addMineral(mineral: Mineral): Boolean {
        // check if the name of the mineral already exists
        if (searchMineralByName(mineral.name) != null) {
            println("This mineral '${mineral.name}' already exists.'")
            return false
        }

        minerals.add(mineral)
        println("Mineral '${mineral.name}' added successfully!")
        return true
    }

    /**
     * Returns a copy of the given mineral with one updated attribute.
     *
     * @param mineral The original mineral to update.
     * @param attribute The name of the attribute to update (e.g., "name", "hardness").
     * @param newValue The new value to set.
     * @return A new Mineral instance with the updated attribute, or null if invalid.
     */
    fun updateMineralAttribute(mineral: Mineral, attribute: String, newValue: String): Mineral? {
        return when (attribute.lowercase()) {
            "name"     -> mineral.copy(name = newValue)
            "color"    -> mineral.copy(color = newValue)
            "luster"   -> mineral.copy(luster = newValue)
            "fracture" -> mineral.copy(fracture = newValue)
            "hardness" -> {
                val hardness = newValue.toDoubleOrNull()
                if (hardness != null && hardness in 1.0..10.0)
                    mineral.copy(hardness = hardness)
                else null
            }
            else -> null
        }
    }

    /**
     * Removes a mineral from the list.
     *
     * @param mineral The mineral to remove.
     * @return True if the mineral was found and removed, false otherwise.
     */
    fun deleteMineral(mineral: Mineral): Boolean {
        if (mineral in minerals) {
            minerals.remove(mineral)
            return true
        }

        return false
    }

    /**
     * Prints a formatted list of minerals.
     *
     * @param list The list of minerals to display (defaults to the full list).
     */
    fun listMinerals(list: List<Mineral> = minerals) {
        if (minerals.isEmpty()) {
            println("No minerals found. Nothing to list!")
            return
        }

        println("\n----- Registered Minerals -----")
        var index = 0
        for (mineral in list) {
            println("${++index}.  " +
                    "Name: ${mineral.name} " +
                    "Luster: ${mineral.luster} " +
                    "Color: ${mineral.color}" +
                    "Hardness: ${mineral.hardness} " +
                    "Fracture: ${mineral.fracture}"
            )
        }
    }

    /**
     * Sorts the minerals alphabetically by name.
     *
     * @return True if sorting was performed, false if the list is empty.
     */
    fun sortMineralsByName(): Boolean {
        if (minerals.isEmpty()) {
            println("No minerals to sort.")
            return false
        }

        minerals.sortBy { it.name.lowercase() }
        println("Minerals sorted alphabetically by name.")
        return true
    }

    /**
     * Filters minerals by a specified attribute and value.
     *
     * @param attribute The attribute to filter by ("name", "color", "hardness", or "fracture").
     * @param filter The value to match.
     * @return A list of minerals matching the filter.
     */
    fun filterMinerals(attribute: String, filter: String): List<Mineral> {
        return when (attribute.lowercase()) {
            "name"     -> minerals.filter { it.name.equals(filter, ignoreCase = true) }
            "color"    -> minerals.filter { it.color.equals(filter, ignoreCase = true) }
            "fracture" -> minerals.filter { it.fracture.equals(filter, ignoreCase = true) }
            "hardness" -> {
                val value = filter.toDoubleOrNull()
                if (value != null) minerals.filter { it.hardness == value }
                else emptyList()
            }

            else -> emptyList()
        }
    }

    /**
     * Searches for a mineral by its name.
     *
     * @param mineralName The name to search for.
     * @return The matching mineral, or null if not found.
     */
    fun searchMineralByName(mineralName: String): Mineral? {
        for (mineral in minerals) {
            if (mineral.name.equals(mineralName, ignoreCase = true)) {
                return mineral
            }
        }

        return null
    }

    /**
     * Returns a read-only list of all minerals.
     */
    fun getAll(): List<Mineral> = minerals.toList()

    /**
     * Replaces all existing minerals with a new list.
     *
     * @param newList The list of minerals to set.
     */
    fun setAll(newList: List<Mineral>) {
        clearAll()
        minerals.addAll(newList)
    }

    /**
     * Removes all minerals from the list.
     */
    fun clearAll() = minerals.clear()

    /**
     * Checks if the mineral list is empty.
     *
     * @return True if empty, false otherwise.
     */
    fun isEmpty() = minerals.isEmpty()
}
