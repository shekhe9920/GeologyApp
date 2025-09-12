package services

import utils.SELECT_OPTION
import utils.INVALID_SELECTION
import models.Location

/**
 * Service class for managing geological locations.
 * Handles creation, updating, deletion, and listing of locations.
 */
object LocationService {

    private val locations = mutableListOf<Location>()

    /**
     * Allows the user to update a specific field of an existing location.
     * Prompts for input and replaces the selected value.
     */
    fun updateLocation() {
        if (locations.isEmpty()) {
            println("Nothing to update! No locations found!")
            return
        }

        println("\n----- Update Location -----")
        listLocations()

        print("Choose a location number to update: ")
        val index = readlnOrNull()?.toIntOrNull()?.minus(1)

        if (index == null || index !in locations.indices) {
            println(INVALID_SELECTION)
            return
        }
        val selected = locations[index]

        println("What do you want to update?")
        println("1. Name")
        println("2. Description")
        println("3. Latitude")
        println("4. Longitude")
        print(SELECT_OPTION)
        when (readlnOrNull()?.trim()) {
            "1" -> {
                println("Enter a new name: ")
                val newName = readlnOrNull() ?: return
                locations[index] = selected.copy(name = newName)
            }

            "2" -> {
                println("Enter new description: ")
                val newDesc = readlnOrNull() ?: return
                locations[index] = selected.copy(description = newDesc)
            }

            "3" -> {
                println("Enter new latitude: ")
                val newLat = readlnOrNull()?.toDoubleOrNull()

                if (newLat != null && newLat in -90.0..90.0) {
                    locations[index] = selected.copy(latitude = newLat)
                } else {
                    println(INVALID_SELECTION)
                }

            }

            "4" -> {
                println("Enter new longitude: ")
                val newLong = readlnOrNull()?.toDoubleOrNull()
                if (newLong != null && newLong in -180.0..180.0) {
                    locations[index] = selected.copy(longitude = newLong)
                } else {
                    println("Invalid latitude!")
                }

            }

            else -> println(INVALID_SELECTION)
        }

        println("Location updated successfully! :D")

    }

    /**
     * Deletes a location from the list based on user selection.
     *
     * Prompts the user to select a location by index, confirms the choice, and
     * removes the location from the internal list if confirmed.
     *
     * If the list is empty or the selection is invalid, the operation is cancelled.
     */
    fun deleteLocation() {
        if (locations.isEmpty()) {
            println("Nothing to delete! No locations found!")
            return
        }

        println("\n----- Delete Location -----")
        listLocations()

        print("Choose a location number to delete: ")
        val index = readlnOrNull()?.toIntOrNull()?.minus(1)

        if (index == null || index !in locations.indices) {
            println(INVALID_SELECTION)
            return
        }

        val selected = locations[index]

        println("Are you sure you want to delete ${selected.name}?: " +
                "(yes/no) ")
        if (readlnOrNull()?.trim() == "yes") {
            locations.remove(selected)
        } else {
            println("Cancelling...")
            return
        }

        println("Delete success!")
    }

    /**
     * Collects user input from the terminal to create a new location.
     *
     * Prompts the user for name, description, latitude, and longitude.
     * If input is valid, creates a new Location object and adds it to the list.
     * Rejects duplicates based on name and validates coordinate ranges.
     */
    fun addLocationFromUserInput() {
        println("\n----- Add New Location -----")

        println("Enter location name: ")
        val name = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        println("Enter description (optional): ")
        val description = readlnOrNull().orEmpty()

        println("Enter latitude (-90 to 90): ")
        val latitude = readlnOrNull()?.toDoubleOrNull()
        if (latitude == null || latitude !in -90.0..90.0) {
            println("Invalid latitude!")
            return
        }

        println("Enter longitude (-180 to 180): ")
        val longitude = readlnOrNull()?.toDoubleOrNull()
        if (longitude == null || longitude !in -180.0..180.0) {
            println("Invalid longitude!")
            return
        }

        val location = Location(name, description, latitude, longitude)
        addLocation(location)
    }


    /**
     * Adds a new location to the list if it does not already exist.
     *
     * @param location The Location object to add.
     * @return true if added successfully, false if already exists.
     */
    fun addLocation(location: Location): Boolean {
        // Check if name already exists (case-insensitive)
        if (searchLocationByName(location.name)) {
            println("This location '${location.name}' already exists.'")
            return false
        }

        locations.add(location)
        println("Location '${location.name}' added successfully.")
        return true
    }

    /**
     * Lists all the registered locations.
     */
    fun listLocations() {
        if (locations.isEmpty()) {
            println("Nothing to list!")
            return
        }

        println("\n----- Registered Locations -----")
        var index = 0;
        for (location in locations) {
            println("${++index}.  " +
                    "Location: ${location.name} " +
                    "Latitude: ${location.latitude} " +
                    "Longitude: ${location.longitude}"
            )
        }
    }


    /**
     * Checks if a location with the given name exists (case-insensitive).
     *
     * @param locationName The name of the location to search for.
     * @return true if found, false otherwise.
     */
    fun searchLocationByName(locationName: String): Boolean {
        for (location in locations) {
            if (location.name.equals(locationName, ignoreCase = true)) {
                return true
            }

        }

        return false;
    }

    /**
     * Retrieves all registered locations.
     *
     * @return a list containing all current Location objects.
     */
    fun getAll(): List<Location> = locations

}