package com.example.geologyappgui.models

/**
 * Represents a mineral with various physical properties.
 *
 * @property name Name of the mineral.
 * @property luster The way the mineral reflects light (e.g., glassy, dull).
 * @property color Visible color of the mineral.
 * @property hardness Hardness on the Mohs scale (1.0 to 10.0).
 * @property fracture The mineral's breakage pattern (e.g., conchoidal, uneven).
 */
data class Mineral(
    val name: String,
    val luster: String,
    val color: String,
    val hardness: Double,
    val fracture: String
)