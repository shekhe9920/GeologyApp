package models

data class Employee(
    val id: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val locations: MutableList<Location>,
    val workSchedule: Map<String, String>, // e.g.: "Monday" -> "08:00–16:00"
    val hourlyWage: Double
)
