package menu

import models.Location
import services.LocationService
import services.LocationService.isEmpty
import services.MineralService
import utils.INVALID_SELECTION
import utils.SELECT_OPTION

object LocationMenuHandler {

    fun locationMenu() {
        while (true) {
            println("\n===== Location Menu =====")
            println("1. List all locations")
            println("2. Add a new location")
            println("3. Update a locations")
            println("4. Delete a location")
            println("5. Search for a location")
            println("0. Back to main menu")
            print("Choose an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> LocationService.listLocations()
                "2" -> addLocation()
                "3" -> updateLocation()
                "4" -> deleteLocation()
                "5" -> searchLocation()
                "0" -> return
                else -> println("Invalid choice. Please try again.")
            }
        }
    }


    /**
     * Collects user input from the terminal to create a new location.
     *
     * Prompts the user for name, description, latitude, and longitude.
     * If input is valid, creates a new Location object and adds it to the list.
     * Rejects duplicates based on name and validates coordinate ranges.
     */
    private fun addLocation() {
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
        LocationService.addLocation(location)
    }

    /**
     * Allows the user to update a specific field of an existing location.
     * Prompts for input and replaces the selected value.
     */
    private fun updateLocation() {
        val locations = LocationService.getAll().toMutableList()
        if (locations.isEmpty()) {
            println("Nothing to update! No locations found!")
            return
        }

        println("\n----- Update Location -----")
        LocationService.listLocations()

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

        val attribute = when (readlnOrNull()?.trim()) {
            "1" -> "name"
            "2" -> "description"
            "3" -> "latitude"
            "4" -> "longitude"

            else -> {
                println(INVALID_SELECTION)
                return
            }
        }

        print("Enter new value for $attribute: ")
        val newValue = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val updated = LocationService.updateLocationAttribute(selected, attribute, newValue)
        if (updated != null) {
            locations[index] = updated
            LocationService.setAll(locations) // saving the updated list back to MineralService
            println("Location '${updated.name}' updated successfully! :D")
        } else {
            println("Failed to update location. Check input.")
        }

        println("Location updated successfully!")
    }

    fun deleteLocation() {
        if (LocationService.isEmpty()) {
            println("No locations found. Nothing to delete!")
            return
        }

        println("\n----- Delete Location -----")
        print("Enter the name of the location to delete: ")
        val name = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val location = LocationService.searchLocationByName(name)

        if (location != null) {
            val deleted = LocationService.deleteLocation(location)

            if (deleted) {
                println("Delete success!")
            } else {
                println("Failed to delete the location.")
            }

        } else {
            println("No locations found. Nothing to delete!")
        }
    }

    private fun searchLocation() {
        println("\n----- Search for Location -----")
        print("Please enter the name of the location to search for: ")
        val name = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val location = LocationService.searchLocationByName(name)

        if (location != null) {
            println("\n Search results for '$name':")
            println("* Name     : ${location.name}")
            println("* Latitude : ${location.latitude}")
            println("* Longitude: ${location.longitude}")

            if (location.minerals.isNotEmpty()) {
                println("* Minerals :")
                location.minerals.forEachIndexed { index, mineral ->
                    println("   ${index + 1}. ${mineral.name} (${mineral.color}, hardness: ${mineral.hardness})")
                }
            } else {
                println("* Minerals : None")
            }
        } else {
            println(" Could not find a location named '$name'.")
        }
    }
}
