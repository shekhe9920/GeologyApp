package menu

import services.LocationService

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
                "1" -> listLocations()
                "2" -> addLocation()
                "3" -> updateLocation()
                "4" -> deleteLocation()
                "5" -> searchLocation()
                "0" -> return
                else -> println("Invalid choice. Please try again.")
            }
        }
    }

    private fun addLocation() {
        // TODO: Implement logic to add a new location
    }

    private fun updateLocation() {
        // TODO: Implement logic to update a location
    }

    private fun listLocations() {
        // TODO: Implement logic to list all locations
    }

    private fun deleteLocation() {
        // TODO: Implement logic to delete a location
    }

    private fun searchLocation() {
        // TODO: Implement logic to search for a location by name
    }
}
