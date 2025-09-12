package services

import models.Mineral

/**
 * Service class for managing minerals.
 * Handles CRUD operations, filtering, and sorting of mineral data.
 */
object MineralService {

    // Internal storage of minerals
    private val minerals = mutableListOf<Mineral>()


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
     * Deletes a mineral from the list.
     */
    fun deleteMineral(mineral: Mineral): Boolean {
        if (mineral in minerals) {
            minerals.remove(mineral)
            return true
        }

        return false
    }

    /**
     * Lists all minerals.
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
                    "Location: ${mineral.name} " +
                    "Luster: ${mineral.luster} " +
                    "Color: ${mineral.color}" +
                    "Hardness: ${mineral.hardness} " +
                    "Fracture: ${mineral.fracture}"
            )
        }
    }

    /**
     * Sorts minerals alphabetically by name.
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
     * Filters minerals based on user input (name, color, hardness, fracture).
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
     * Searches for a mineral by name and displays its information.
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
     * Returns the internal list of minerals (read-only).
     */
    fun getAll(): List<Mineral> = minerals

    /**
     *
     */
    fun setAll(newList: List<Mineral>) {
        clearAll()
        minerals.addAll(newList)
    }

    /**
     * Clears all the minerals.
     */
    fun clearAll() = minerals.clear()

    /**
     * Check if there is any minerals in the list.
     *
     * @return Boolean True
     */
    fun isEmpty() = minerals.isEmpty()
}
