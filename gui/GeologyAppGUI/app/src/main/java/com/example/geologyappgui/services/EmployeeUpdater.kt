package services

import models.Employee
import services.EmployeeService.searchEmployeeByFullName
import services.EmployeeService.searchEmployeeByPhoneNumber

/**
 * Provides modular update functions for modifying employee fields such as
 * name, phone, locations, work schedule, and hourly wage.
 * Each update method returns a new Employee instance if changes were made.
 */
object EmployeeUpdater {

    /**
     * Updates the first and/or last name of an employee.
     *
     * @param employee The employee to update.
     * @return Updated employee or null if no change was made.
     */
    fun updateName(employee: Employee): Employee? {
        println("Enter new first name (leave blank to keep '${employee.firstName}'): ")
        val newFirst = readlnOrNull()?.takeIf { it.isNotBlank() } ?: employee.firstName

        println("Enter new last name (leave blank to keep '${employee.lastName}'): ")
        val newLast = readlnOrNull()?.takeIf { it.isNotBlank() } ?: employee.lastName

        // Avoid duplicate names (but allow if it's the same person)
        val existing = searchEmployeeByFullName(newFirst, newLast)
        if (existing != null && existing.id != employee.id) {
            println("An employee with that full name already exists!")
            return null
        }

        println("Name updated successfully!")
        return employee.copy(firstName = newFirst, lastName = newLast)
    }

    /**
     * Updates the employee's phone number.
     *
     * @param employee The employee to update.
     * @return Updated employee or null if no change was made.
     */
    fun updatePhone(employee: Employee): Employee? {
        println("Enter new phone number: ")
        val newPhone = readlnOrNull()?.takeIf { it.isNotBlank() } ?: employee.phone

        // check if the phone number exists:
        val existing = searchEmployeeByPhoneNumber(newPhone)
        if (existing != null && existing.id != employee.id) {
            println("An employee with that phone number already exists!")
            return null
        }

        println("Phone number updated successfully to $newPhone")
        return employee.copy(phone = newPhone)
    }

    /**
     * Updates the employee's list of assigned locations.
     *
     * @param employee The employee to update.
     * @return Updated employee or null if no valid input was given.
     */
    fun updateLocation(employee: Employee): Employee? {
        println("Enter new location(s) (comma-separated), or leave blank to keep current:")
        val allLocations = LocationService.getAll()
        for ((i, loc) in allLocations.withIndex()) {
            println("${i + 1}. ${loc.name}")
        }

        val indexes = readlnOrNull()
            ?.split(",")
            ?.mapNotNull { it.trim().toIntOrNull()?.minus(1) }
            ?.filter { it in allLocations.indices }

        if (!indexes.isNullOrEmpty()) {
            val newLocations = indexes.map { allLocations[it] }.toMutableList()
            println("Locations updated.")
            return employee.copy(locations = newLocations)
        } else {
            println("No changes made to locations.")
            return null
        }
    }

    /**
     * Updates the employee's weekly work schedule.
     *
     * @param employee The employee to update.
     * @return Updated employee with modified schedule.
     */
    fun updateWorkSchedule(employee: Employee): Employee? {
        val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday")
        val newSchedule = employee.workSchedule.toMutableMap()

        for (day in days) {
            println("Current work hours for $day: ${newSchedule[day] ?: "None"}")
            println("Enter new hours for $day (e.g. 08:00–16:00), or press Enter to keep current:")
            val input = readlnOrNull()?.takeIf { it.isNotBlank() }
            if (input != null) {
                newSchedule[day] = input
            }
        }

        println("Work schedule updated successfully!")
        return employee.copy(workSchedule = newSchedule)
    }

    /**
     * Updates the employee's hourly wage.
     *
     * @param employee The employee to update.
     * @return Updated employee or null if input is invalid.
     */
    fun updateHourlyWage(employee: Employee): Employee? {
        println("Enter the new hourly wage for ${employee.firstName} ${employee.lastName}: ")

        val newHourlyWage = readlnOrNull()?.toDoubleOrNull()?.takeIf { it > 0 }
            ?: run {
                println("Invalid input. Must be a number greater than 0.")
                return null
            }

        println("Hourly wage updated successfully to: $newHourlyWage")
        return employee.copy(hourlyWage = newHourlyWage)
    }
}