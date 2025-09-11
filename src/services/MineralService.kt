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
        if (minerals.isEmpty()) {
            println("No minerals found. Nothing to delete!")
            return
        }

        println("\n----- Delete Mineral -----")
        listMinerals()

        print("Choose a mineral number to delete: ")
        val index = readlnOrNull()?.toIntOrNull()?.minus(1)

        if (index == null || index !in minerals.indices) {
            println("Invalid selection!")
            return
        }

        val selected = minerals[index]

        println("Are you sure you want to delete ${selected.name}?: " +
                "(yes/no) ")
        if (readlnOrNull()?.trim() == "yes") {
            minerals.remove(selected)
        } else {
            println("Cancelling...")
            return
        }

        println("Delete success!")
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
        println("✅ Minerals sorted alphabetically by name.")
        return true
    }

    /**
     * Filters minerals based on user input (name, color, hardness, fracture).
     */
    fun filterMinerals() {
        if (minerals.isEmpty()) {
            println("No minerals found. Nothing to filter!")
            return
        }



        println("\n----- Filter Minerals -----")
        println("What do you want to filter by?")
        println("1. Name")
        println("2. Color")
        println("3. Hardness")
        println("4. Fracture")
        print("Please enter a number from the options above: ")
        val result: List<Mineral> = when (readlnOrNull()?.trim()) {
            "1" -> {
                println("Enter a name to filter by: ")
                val name = readlnOrNull() ?: return
                minerals.filter { it.name.equals(name, true) }
            }

            "2" -> {
                println("Enter a color to filter by: ")
                val color = readlnOrNull() ?: return
                minerals.filter { it.color.equals(color, true) }
            }

            "3" -> {
                println("Enter a hardness to filter by (1.0 to 10.0): ")
                val hardness = readlnOrNull()?.toDoubleOrNull()
                if (hardness != null && hardness in 1.0..10.0) {
                    minerals.filter { it.hardness == hardness }
                } else {
                    println("Invalid hardness!")
                    return
                }
            }

            "4" -> {
                println("Enter the fracture to filter by: ")
                val fracture = readlnOrNull() ?: return
                minerals.filter { it.fracture.equals(fracture, true) }
            }

            else -> {
                println("Invalid selection!")
                return
            }
        }

        listMinerals(result)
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

    /**
     * Clears all the minerals.
     */
    fun clearAll() = minerals.clear()
}
