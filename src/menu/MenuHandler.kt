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
                "1" -> EmployeeMenuHandler.employeeMenu()
                "2" -> LocationMenuHandler.locationMenu()
                "3" -> MineralMenuHandler.mineralMenu()
                "0" -> {
                    println("Exiting program. Goodbye!")
                    return
                }
                else -> println("Invalid option. Try again.")
            }
        }
    }


}