# GeologyApp

## Description

GeologyApp is a Kotlin-based terminal application that allows users to manage:
- Employees (with work schedules and assigned locations)
- Locations (with coordinates and mineral presence)
- Minerals (with properties like hardness, color, luster, etc.)

The system provides full CRUD functionality for each entity.

## Structure

The app follows a layered architecture:
- `models/`: Data models (`Employee`, `Location`, `Mineral`)
- `services/`: Business logic
- `menu/`: Menu handlers for user interaction
- `data/SampleData.kt`: Preloaded sample data for quick testing
- `main.kt`: Entry point of the app

## How to Run

Make sure you have Kotlin set up. Then, run the `main.kt` file:

```bash
kotlinc -include-runtime -d GeologyApp.jar main.kt
java -jar GeologyApp.jar
```

Or use your IDE (e.g. IntelliJ IDEA) to run `main.kt`.

## Sample Data

When launching, the app auto-loads sample data (1 employee, 2 locations, 2 minerals) via `SampleData.kt`.

## Features Implemented

- [x] Add / update / delete employees
- [x] Add / update / delete locations and assign minerals
- [x] Add / update / delete minerals
- [x] Filter and search minerals
- [x] Salary calculator based on schedule and hourly wage
- [x] Sorting minerals by name

## UML

![UML Diagram](UML.png)

## Notes

- Hardness must be between 1.0 and 10.0
- Employee schedule uses days as keys, e.g., `"Monday" -> "08:00–16:00"`

---

## Task 2: Jetpack Compose UI Sketch

This sketch shows the design of a mobile screen for searching minerals in the app:

![Mineral Search Sketch](src/assets/mineral_search_sketch.png)

---
Created by Karwan Shekhe

This project is a simple console-based geology application built in Kotlin. It allows users to manage data related to employees, minerals, and locations. It was developed as part of an **obligatory assignment** in the _Mobile Programming_ course at NTNU (PROG2007).

This project contains two parts:
- `src/` – CLI version (Task 1)
- `gui/` – Android Compose version (Task 2)