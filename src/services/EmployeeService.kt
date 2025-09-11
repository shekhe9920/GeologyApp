package services

import models.Employee
import models.Location
import services.LocationService.listLocations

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
        val employee = searchEmployeeByFullName(employee.firstName, employee.lastName)
        if (employee == null) {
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
        if (employees.isEmpty()) {
            println("No employees found. Nothing to update!")
            return
        }
        println("Please enter the ID of the employee you want to update: ")
        val id = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return
        val employee = searchEmployeeById(id) ?: return

        println("\n----- Update Employee -----")
        println("What do you want to update?")
        println("1. Name")
        println("2. Phone")
        println("3. Location")
        println("4. Work schedule")
        println("5. Hourly wage")
        print("Please enter a number from the options above: ")
        when (readlnOrNull()?.trim()) {
            "1" -> {
                println("Enter new first name (leave blank to keep '${employee.firstName}'): ")
                val newFirst = readlnOrNull()?.takeIf { it.isNotBlank() } ?: employee.firstName

                println("Enter new last name (leave blank to keep '${employee.lastName}'): ")
                val newLast = readlnOrNull()?.takeIf { it.isNotBlank() } ?: employee.lastName

                // check for duplicates before accepting the new name
                if (searchEmployeeByFullName(newFirst, newLast) == null) {
                    println("An employee with that full name already exists!")
                    return
                }

                val updatedName = employee.copy(firstName = newFirst, lastName = newLast)
                employees[employees.indexOf(employee)] = updatedName
                println(" Name updated successfully!")

            }

            "2" -> {
                println("Enter new phone number: ")
                val newPhone = readlnOrNull()?.takeIf { it.isNotBlank() } ?: employee.phone

                // check if the phone number exists:
                if (employees.any { it.phone == newPhone && it.id != employee.id }) {
                    println("An employee with that phone number already exists!")
                    return
                }
                val updatedEmployee = employee.copy(phone = newPhone)
                employees[employees.indexOf(employee)] = updatedEmployee
                println("Phone number updated successfully to ${employee.phone}")
            }

            "3" -> {
                // TODO: implement 'update location'
            }

            "4" -> {
                // TODO: implement 'update work schedule'
            }

            "5" -> {
                println("Enter the new hourly wage for ${employee.firstName} ${employee.lastName}: ")
                val newHourlyWage = readlnOrNull()?.toDoubleOrNull()?.takeIf { it > 0 } ?: return
                println("Hourly wage updated successfully to: $newHourlyWage")
            }

            else -> println("Invalid selection!")
        }
    }

    /**
     * Deletes an employee.
     */
    fun deleteEmployee() {
        println("\n----- Remove A Employee -----")
        println("Enter the id of the employee to remove: ")
        val id = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return

        val employee = searchEmployeeById(id)
        if (employee == null) {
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
        if (employees.isEmpty()) {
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
    fun calculateMonthlySalaryForEmployee(id: String): Double {
        val employee = searchEmployeeById(id)
        if (employee == null) {
            println("Employee not found.")
            return 0.0
        }

        // the total days the employee works
        val workingDays = employee.workSchedule.size

        // "08:00–16:00"
        val hoursPerDay = 8

        val totalHours = workingDays * hoursPerDay
        val monthlySalary = totalHours * employee.hourlyWage

        return monthlySalary
    }

    /**
     * Calculates and prints monthly salaries for all employees.
     */
    fun calculateMonthlySalariesForAll() {
        println("\n----- Retrieve Monthly Salaries -----")
        println("Select one of these two options:")
        println("1. Specific employee")
        println("2. All employees")
        print("Please enter a number from the options above: ")

        when(readlnOrNull()?.trim()) {
            "1" -> {
                println("Enter the ID of the employee: ")
                val id = readlnOrNull()?.takeIf { it.isNotBlank() } ?: return
                val employee = searchEmployeeById(id)
                if (employee == null) {
                    println("No employee found with ID: $id")
                    return
                }

                val monthlySalary = calculateMonthlySalaryForEmployee(id)
                println("\t The monthly salary of ${employee.firstName} ${employee.lastName}: $monthlySalary")
            }

            "2" -> {
                println("Monthly salary of all employees: ")
                for (employee in employees) {
                    println(" (${employee.id}) ${employee.firstName} ${employee.lastName}: " +
                            "${calculateMonthlySalaryForEmployee(employee.id)}")

                }
            }

            else -> println("Invalid selection!")
        }
    }

    /**
     * Checks if an employee with given ID already exists.
     */
    fun searchEmployeeById(employeeId: String): Employee? {
        for (employee in employees) {
            if (employee.id == employeeId) {
                return employee
            }
        }

        return null
    }

    fun searchEmployeeByFullName(fName: String, lName: String): Employee? {
        for (employee in employees) {
            if (employee.firstName == fName && employee.lastName == lName) {
                return employee
            }
        }

        return null
    }

    /**
     * Returns all registered employees.
     */
    fun getAll(): List<Employee> = employees
}
