package models

import com.example.geologyappgui.models.Mineral

/**
 * Represents a geographic location where minerals are collected or studied.
 *
 * @property name Name of the location.
 * @property description Description of the location's purpose or environment.
 * @property latitude Latitude coordinate.
 * @property longitude Longitude coordinate.
 * @property minerals List of minerals found at this location.
 */
data class Location(
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val minerals: MutableList<Mineral> = mutableListOf()
)