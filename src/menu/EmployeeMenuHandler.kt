package menu

import services.EmployeeService

/**
 * Handles all employee-related menu interactions in the system.
 *
 * This object acts as a submenu under the main menu.
 */
object EmployeeMenuHandler {

    const val SELECT_OPTION = "Please select an option: "
    const val INVALID_SELECTION = "Invalid selection!"

    /**
     * Displays and handles the employee management submenu.
     * Includes options for listing, adding, updating, and deleting employees.
     */
     fun employeeMenu() {
        while (true) {
            println("\n===== EMPLOYEE MENU =====")
            println("1. List all employees")
            println("2. Add a new employee")
            println("3. Update a employee information")
            println("4. Remove a employee")
            println("5. Show monthly salary")
            println("6. Search for employee")
            println("0. Return to Main Menu")

            when (readlnOrNull()?.trim()) {
                "0" -> return
                "1" -> listEmployees()
                "2" -> EmployeeService.addEmployeeFromUserInput()
                "3" -> EmployeeService.updateEmployee()
                "4" -> EmployeeService.deleteEmployee()
                "5" -> monthlySalary()
                "6" -> searchEmployees()

                else -> println(INVALID_SELECTION)
            }
        }
    }

    /**
     * Provides options for listing employees, including:
     * - Sort by last name
     * - Filter by location
     * - List all employees unsorted
     */
    private fun listEmployees() {
        println(SELECT_OPTION)
        println("1. Sort employees by last name")
        println("2. List all employees from a specific location")
        println("3. Just list all employees")

        when (readlnOrNull()?.trim()) {
            "1" -> EmployeeService.sortEmployeesByLastName()
            "2" -> EmployeeService.listEmployeesByLocation()
            "3" -> EmployeeService.listEmployees()
            else -> println(INVALID_SELECTION)
        }
    }

    /**
     * Offers different search options:
     * - Search by ID
     * - Search by full name (first and last)
     * - Search by phone number
     * Validates input and calls corresponding service functions.
     */
    private fun searchEmployees() {
        println(SELECT_OPTION)
        println("1. Search by ID")
        println("2. Search full name")
        println("3. Search phone number")

        when (readlnOrNull()?.trim()) {
            "1" -> {
                println("Enter the ID: ")
                val id = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return
                EmployeeService.searchEmployeeById(id)
            }

            "2" -> {
                println("Enter the full name(first and last): ")
                val fullName = readlnOrNull()?.trim()

                val parts = fullName?.split("\\s+".toRegex()) ?: return

                if (parts.size < 2) {
                    println("Please enter both first and last name.")
                    return
                }

                val fName = parts.first()
                val lName = parts.last()

                val result = EmployeeService.searchEmployeeByFullName(fName, lName)
                if (result != null) {
                    println("Found: ${result.firstName} ${result.lastName} (ID: ${result.id})")
                } else {
                    println("Employee not found.")
                }
            }

            "3" -> {
                println("Enter the phone number: ")
                val phone = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return
                EmployeeService.searchEmployeeByPhoneNumber(phone)
            }

            else -> println(INVALID_SELECTION)
        }

    }

    /**
     * Displays salary information.
     * - Option 1: Show monthly salary for one employee
     * - Option 2: Show monthly salaries for all employees
     */
    private fun monthlySalary() {
        println(SELECT_OPTION)
        println("1. Retrieve monthly salary for one employee")
        println("2. Retrieve monthly salary for all employees")
        when (readlnOrNull()?.trim()) {
            "1" -> {
                println("Enter the ID: ")
                val id = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return
                val employee = EmployeeService.searchEmployeeById(id)

                if (employee == null) {
                    println("Invalid ID!")
                    return
                }
                val monthlyWage = EmployeeService.calculateMonthlySalaryForEmployee(id)
                println("(${employee.id}) " +
                        "${employee.firstName} ${employee.lastName}: " +
                        "Monthly Wage = $monthlyWage")
            }

            "2" -> {
                EmployeeService.calculateMonthlySalariesForAll()
            }

            else -> {
                println(INVALID_SELECTION)
                return
            }
        }

    }


}