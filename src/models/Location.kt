package models

data class Location(
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val minerals: MutableList<Mineral> = mutableListOf()
)