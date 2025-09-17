package models

/**
 * Represents an employee working at one or more locations.
 *
 * @property id Unique identifier for the employee.
 * @property firstName The employee’s first name.
 * @property lastName The employee’s last name.
 * @property phone Contact phone number.
 * @property locations List of work locations associated with the employee.
 * @property workSchedule A map of weekdays to working hours (e.g., "Monday" -> "08:00–16:00").
 * @property hourlyWage The employee's hourly wage in local currency.
 */
data class Employee(
    val id: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val locations: MutableList<Location>,
    val workSchedule: Map<String, String>, // e.g.: "Monday" -> "08:00–16:00"
    val hourlyWage: Double
)
