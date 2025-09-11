package services

import models.Employee
import models.Location

/**
 * Service class for managing employees (geologists).
 * Handles registration, updates, salary calculations, and filtering.
 */
object EmployeeService {

    // Internal list of all employees
    private val employees = mutableListOf<Employee>()

    /**
     * Adds a new employee (from user input).
     */
    fun addEmployeeFromUserInput() {
        println("\n----- Add New Employee -----")

        // Cheking if there are any available location to add this new employee:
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

    fun addEmployee(employee: Employee): Boolean {
        if (searchEmployeeByFullName(employee.firstName, employee.lastName)) {
            println("A employee with this first and last name already exists!")
            return false
        }

        employees.add(employee)
        println("Employee with the id='${employee.id}' added successfully!")
        return true
    }

    /**
     * Updates an existing employee (selected by user).
     */
    fun updateEmployee() {
        // TODO: Allow updating phone, working hours, locations, etc.
    }

    /**
     * Deletes an employee.
     */
    fun deleteEmployee() {
        println("\n----- Remove A Employee -----")
        println("Enter the id of the employee to remove: ")
        val id = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        if (!searchEmployeeById(id)) {
            println("No employee with the id='${id}' exists!")
            return
        }

        val removed = employees.removeIf { it.id == id }
        if (removed) {
            println("Employee with the id='${id}' removed successfully!")
        } else {
            println("Failed to remove employee with the id='${id}'.")
        }
    }

    /**
     * Lists all employees.
     */
    fun listEmployees() {
        if (employees.isEmpty()) {
            println("No employees available!")
            return
        }

        println("\n----- All Employees -----")
        var index = 0
        for (employee in employees) {
            println("${++index}. Full name: ${employee.firstName} ${employee.lastName}")
            println("   ID: ${employee.id}")
            println("   Phone number: ${employee.phone}")
            println("   Hourly wage: ${employee.hourlyWage} NOK")

            // show location names
            val locationNames = employee.locations.joinToString(", ") { it.name }
            println("   Locations: $locationNames")

            // show work schedule
            println("   Work schedule:")
            for ((day, hours) in employee.workSchedule) {
                println("     - $day: $hours")
            }

            println() // extra line between employees
        }
    }

    /**
     * Sorts employees alphabetically by last name.
     */
    fun sortEmployeesByLastName(): Boolean {
        if (employees.size < 0) {
            println("No Employees found. Nothing to sort!")
            return false
        }

        employees.sortByDescending { it.lastName }
        return true
    }

    /**
     * Returns employees working at a specific location.
     */
    fun getEmployeesByLocation(location: Location): List<Employee> {
        if (employees.isEmpty()) {
            println("No Employees to list.")
            return emptyList()
        }

        return employees.filter { it.locations.equals(location) }
    }

    /**
     * Calculates and prints monthly salary for a selected employee.
     */
    fun calculateMonthlySalaryForEmployee() {
        // TODO: Ask for employee and calculate based on hours and hourly rate
    }

    /**
     * Calculates and prints monthly salaries for all employees.
     */
    fun calculateMonthlySalariesForAll() {
        // TODO: Loop through all employees and show salary
    }

    /**
     * Checks if an employee with given ID already exists.
     */
    fun searchEmployeeById(employeeId: String): Boolean {
        for (employee in employees) {
            if (employee.id == employeeId) {
                return true
            }
        }

        return false
    }

    fun searchEmployeeByFullName(fName: String, lName: String): Boolean {
        for (employee in employees) {
            if (employee.firstName == fName && employee.lastName == lName) {
                return true
            }
        }

        return false
    }

    /**
     * Returns all registered employees.
     */
    fun getAll(): List<Employee> = employees
}
