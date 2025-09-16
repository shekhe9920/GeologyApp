package menu

import models.Employee
import utils.SELECT_OPTION
import utils.INVALID_SELECTION
import services.EmployeeService
import services.EmployeeService.addEmployee
import services.EmployeeService.calculateMonthlySalaryForEmployee
import services.LocationService

/**
 * Handles all employee-related menu interactions in the system.
 *
 * This object acts as a submenu under the main menu.
 */
object EmployeeMenuHandler {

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
                "2" -> addEmployeeFromUserInput()
                "3" -> EmployeeService.updateEmployee()
                "4" -> EmployeeService.deleteEmployee()
                "5" -> monthlySalary()
                "6" -> searchEmployees()

                else -> println(INVALID_SELECTION)
            }
        }
    }

    /**
     * Adds a new employee (from user input).
     */
    fun addEmployeeFromUserInput() {
        println("\n----- Add New Employee -----")

        // Checking if there are any available location to add this new employee:
        val allocations = LocationService.getAll()
        if (allocations.isEmpty()) {
            println("No available locations to assign!")
            return
        }

        println("Choose a location(s) for the employee(s) (comma-separated numbers): ")
        for (i in allocations.indices) {
            val loc = allocations[i]
            println("${i + 1}. ${loc.name}")
        }

        val locationIndexes = readlnOrNull()
            ?.split(",")
            ?.mapNotNull { it.trim().toIntOrNull()?.minus(1) }
            ?.filter { it in allocations.indices }
            ?: return

        val selectedLocation = locationIndexes.map { allocations[it] }.toMutableList()

        println("Enter the first name: ")
        val fName = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        println("Enter the last name: ")
        val lName = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        println("Enter the phone number: ")
        val phone = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        // work schedule:
        val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday")
        val schedule = mutableMapOf<String, String>()
        for (day in days) {
            println("Enter work hours for $day (e.g., 08:00–16:00), or leave blank if not working:")
            val hours = readlnOrNull()?.takeIf { it.isNotBlank() }
            if (hours != null) {
                schedule[day] = hours
            }
        }

        println("Enter the hourly wage: ")
        val hWage = readlnOrNull()?.toDoubleOrNull()?.takeIf { it > 0 } ?: return

        val id = java.util.UUID.randomUUID().toString()

        val employee = Employee(
            id,fName, lName, phone,
            selectedLocation, schedule, hWage
        )

        addEmployee(employee)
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
                val monthlySalary = calculateMonthlySalaryForEmployee(id)
                println("\t The monthly salary of ${employee.firstName} ${employee.lastName}: $monthlySalary")
            }

            "2" -> {
                println("Monthly salary of all employees: ")
                for (employee in EmployeeService.getAll()) {
                    println(
                        " (${employee.id}) ${employee.firstName} ${employee.lastName}: " +
                                "${calculateMonthlySalaryForEmployee(employee.id)}"
                    )
                }
            }

            else -> {
                println(INVALID_SELECTION)
                return
            }
        }

    }




}