package services

import models.Location
import com.example.geologyappgui.services.MineralService.clearAll

/**
 * Service class for managing geological locations.
 * Handles creation, updating, deletion, and listing of locations.
 */
object LocationService {

    private val locations = mutableListOf<Location>()


    /**
     * Updates a specific attribute of a location.
     *
     * @param location The location to update
     * @param attribute The attribute to change/update.
     * @param newValue The new value to add.
     */
    fun updateLocationAttribute(location: Location, attribute: String, newValue: String,): Location? {
        return when (attribute.lowercase()) {
            "name" -> location.copy(name = newValue)

            "description" -> location.copy(description = newValue)

            "latitude" -> {
                val latitude = newValue.toDoubleOrNull()
                if (latitude != null && latitude in -90.0..90.0) {
                    location.copy(latitude = latitude)
                } else null
            }

            "longitude" -> {
                val longitude = newValue.toDoubleOrNull()
                if (longitude != null && longitude in -180.0..180.0) {
                    location.copy(longitude = longitude)
                } else null
            }

            else -> null
        }
    }

    /**
     * Deletes a location from the list based on user selection.
     *
     * Prompts the user to select a location by index, confirms the choice, and
     * removes the location from the internal list if confirmed.
     *
     * If the list is empty or the selection is invalid, the operation is cancelled.
     *
     * @param location The location to delete.
     * @return Boolean True if deletion is successful, false otherwise.
     */
    fun deleteLocation(location: Location): Boolean {
        if (location in locations) {
            locations.remove(location)
            return true
        }

        return false
    }


    /**
     * Adds a new location to the list if it does not already exist.
     *
     * @param location The Location object to add.
     * @return true if added successfully, false if already exists.
     */
    fun addLocation(location: Location): Boolean {
        // Check if name already exists (case-insensitive)
        if (searchLocationByName(location.name) != null) {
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
            println(" Nothing to list!")
            return
        }

        println("\n----- Registered Locations -----")
        locations.forEachIndexed { index, location ->
            println("\n${index + 1}. ${location.name}")
            println("   * Description: ${location.description}")
            println("   * Latitude   : ${location.latitude}")
            println("   * Longitude  : ${location.longitude}")

            if (location.minerals.isNotEmpty()) {
                println("   * Minerals   :")
                location.minerals.forEachIndexed { i, mineral ->
                    println("      ${i + 1}. ${mineral.name} (${mineral.color}, hardness: ${mineral.hardness})")
                }
            } else {
                println("   * Minerals   : None")
            }
        }
    }

    /**
     * Checks if a location with the given name exists (case-insensitive).
     *
     * @param locationName The name of the location to search for.
     * @return true if found, false otherwise.
     */
    fun searchLocationByName(locationName: String): Location? {
        for (location in locations) {
            if (location.name.equals(locationName, ignoreCase = true)) {
                return location
            }

        }

        return null
    }

    /**
     * Replaces all stored locations with a new list.
     *
     *  @param newList The list of locations to set as the new state.
     */
    fun setAll(newList: List<Location>) {
        clearAll()
        locations.addAll(newList)
    }

    /**
     * Retrieves all registered locations.
     *
     * @return a list containing all current Location objects.
     */
    fun getAll(): List<Location> = locations

    /**
     * Checks if the location list is empty
     *
     * @return Boolean True if it is empty, false otherwise.
     */
    fun isEmpty() = locations.isEmpty()


}