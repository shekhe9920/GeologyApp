package menu

/**
 * Handles the main application menu and submenus for managing employees, locations, and minerals.
 */
object MenuHandler {

    /**
     * Displays the main menu and routes user to appropriate submenus.
     */
    fun mainMenu() {
        while (true) {
            println("\n===== MAIN MENU =====")
            println("1. Manage Employees")
            println("2. Manage Locations")
            println("3. Manage Minerals")
            println("0. Exit")
            print("Choose an option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> employeeMenu()
                "2" -> locationMenu()
                "3" -> mineralMenu()
                "0" -> {
                    println("Exiting program. Goodbye!")
                    return
                }
                else -> println("Invalid option. Try again.")
            }
        }
    }

    /**
     * Displays and handles the employee management submenu.
     * Includes options for listing, adding, updating, and deleting employees.
     */
    private fun employeeMenu() {
        // TODO: Implement employee options (list, add, update, delete)
    }

    /**
     * Displays and handles the location management submenu.
     * Includes options for listing, adding, updating, and deleting locations.
     */
    private fun locationMenu() {
        // TODO: Implement location options (list, add, update, delete)
    }

    /**
     * Displays and handles the mineral management submenu.
     * Includes options for listing, adding, filtering, sorting, and deleting minerals.
     */
    private fun mineralMenu() {
        // TODO: Implement mineral options (list, add, filter, sort, delete)
    }
}