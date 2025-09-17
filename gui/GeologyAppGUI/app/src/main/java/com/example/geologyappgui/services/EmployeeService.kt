package services

import models.Employee
import models.Location
import utils.INVALID_SELECTION
import utils.SELECT_OPTION

/**
 * Service class for managing employees (geologists).
 * Handles registration, updates, salary calculations, and filtering.
 */
object EmployeeService {

    // Internal list of all employees
    private val employees = mutableListOf<Employee>()

    /**
     * Adds a new employee to the list of employees.
     *
     * @param employee An employee object.
     * @return Boolean True if its able to add the employee, false otherwise.
     */
    fun addEmployee(employee: Employee): Boolean {
        val employee = searchEmployeeByFullName(
            employee.firstName,
            employee.lastName
        )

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
        print(SELECT_OPTION)
        val updated: Employee? = when (readlnOrNull()?.trim()) {
            "1" -> EmployeeUpdater.updateName(employee)
            "2" -> EmployeeUpdater.updatePhone(employee)
            "3" -> EmployeeUpdater.updateLocation(employee)
            "4" -> EmployeeUpdater.updateWorkSchedule(employee)
            "5" -> EmployeeUpdater.updateHourlyWage(employee)
            else -> {
                println(INVALID_SELECTION)
                return
            }
        }

        updated?.let {
            employees[employees.indexOf(employee)] = it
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
     * Retrieves all employees that works in a specific location.
     */
    fun listEmployeesByLocation() {
        val locations = LocationService.getAll()
        if (locations.isEmpty()) {
            println("No locations available.")
            return
        }

        println("Select a location:")
        for ((i, loc) in locations.withIndex()) {
            println("${i + 1}. ${loc.name}")
        }

        val index = readlnOrNull()?.toIntOrNull()?.minus(1)
        if (index == null || index !in locations.indices) {
            println("Invalid selection.")
            return
        }

        val selectedLocation = locations[index]
        val employees = getEmployeesByLocation(selectedLocation)

        if (employees.isEmpty()) {
            println("No employees found at '${selectedLocation.name}'.")
            return
        }

        println("\nEmployees at ${selectedLocation.name}:")
        employees.forEachIndexed { i, emp ->
            println("${i + 1}. ${emp.firstName} ${emp.lastName} (${emp.id})")
        }
    }


    /**
     * Sorts employees alphabetically by last name.
     *
     * @return Boolean False if there is no employees, true if the list was filtered.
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
     *
     * @param location The location to filter by.
     * @return filteredEmployees All employees working on that location.
     */
    fun getEmployeesByLocation(location: Location): List<Employee> {
        if (employees.isEmpty()) {
            println("No Employees to list.")
            return emptyList()
        }

        val filteredEmployees = mutableListOf<Employee>()

        for (employee in employees) {
            if (employee.locations.contains(location)) {
                filteredEmployees.add(employee)
            }
        }

        return filteredEmployees
    }

    /**
     * Calculates and prints monthly salary for a selected employee.
     *
     * @param employeeId ID of the employee.
     * @return monthlySalary Monthly salary of that employee.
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
     * Checks if an employee with given ID already exists.
     *
     * @param employeeId ID of the employee to find.
     * @return employee The employee that it searched for, null otherwise.
     */
    fun searchEmployeeById(employeeId: String): Employee? {
        for (employee in employees) {
            if (employee.id == employeeId) {
                return employee
            }
        }

        return null
    }

    /**
     * Searches for employee by full name.
     *
     * @param fName First name of the employee
     * @param lName Last name of hte employee
     * @return employee The employee that it searched for, null otherwise.
     */
    fun searchEmployeeByFullName(fName: String, lName: String): Employee? {
        for (employee in employees) {
            if (employee.firstName == fName && employee.lastName == lName) {
                return employee
            }
        }

        return null
    }

    /**
     * Search for an employee by phone number
     *
     * @param phoneNumber The phone nr of the employee to search for.
     * @return employee The employee that it searched for, null otherwise.
     */
    fun searchEmployeeByPhoneNumber(phoneNumber: String): Employee? {
        for (employee in employees) {
            if (employee.phone == phoneNumber) {
                return employee
            }
        }

        return null
    }

    /**
     * Returns all registered employees.
     */
    fun getAll(): List<Employee> = employees

    /**
     * Returns total of employees.
     */
    fun totalEmployees(): Int = employees.size
}
