package data

import com.example.geologyappgui.models.Mineral
import com.example.geologyappgui.services.MineralService
import models.*
import services.*

const val WORKTIME = "08:00–16:00"

object SampleData {
    fun initSampleData() {
        // minerals:
        val quartz = Mineral("Quartz", "Glassy", "White", 7.0, "Conchoidal")
        val feldspar = Mineral("Feldspar", "Dull", "Pink", 6.0, "Uneven")

        MineralService.addMineral(quartz)
        MineralService.addMineral(feldspar)

        // locations with minerals
        val trondheim = Location(
            name = "Trondheim",
            description = "Research area",
            latitude = 63.4305,
            longitude = 10.3951,
            minerals = mutableListOf(quartz)
        )

        val tromso = Location(
            name = "Tromsø",
            description = "Northern site",
            latitude = 69.6496,
            longitude = 18.9560,
            minerals = mutableListOf(feldspar, quartz)
        )

        LocationService.addLocation(trondheim)
        LocationService.addLocation(tromso)

        // work schedule:
        val schedule = mapOf(
            "Monday" to WORKTIME,
            "Tuesday" to WORKTIME,
            "Wednesday" to WORKTIME,
            "Thursday" to WORKTIME,
            "Friday" to WORKTIME
        )

        // employee:
        val employee = Employee(
            id = "123456",
            firstName = "Karwan",
            lastName = "Shekhe",
            phone = "95866547",
            locations = mutableListOf(trondheim, tromso),
            workSchedule = schedule,
            hourlyWage = 250.0
        )

        EmployeeService.addEmployee(employee)
    }
}
