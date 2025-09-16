import data.SampleData
import menu.MenuHandler

/**
 * Entry point of the application.
 *
 * - Loads sample data for testing purposes.
 * - Launches the main menu to interact with the system.
 */
fun main() {
    SampleData.initSampleData() // Load sample data (employees, locations, minerals)
    MenuHandler.mainMenu()      // Start the main menu loop
}
