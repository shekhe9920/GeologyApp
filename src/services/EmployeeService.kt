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
        // TODO: Prompt for name, ID, phone, hourly wage, etc.
        // TODO: Validate and add to employees list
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
        // TODO: Let user pick and remove an employee from the list
    }

    /**
     * Lists all employees.
     */
    fun listEmployees() {
        // TODO: Print details of all employees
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

    /**
     * Returns all registered employees.
     */
    fun getAll(): List<Employee> = employees
}
