import java.util.*

data class Patient(
    val id: Int,
    val name: String,
    val age: Int,
    val disease: String
)

data class Doctor(
    val id: Int,
    val name: String,
    val specialization: String
)

data class Appointment(
    val patient: Patient,
    val doctor: Doctor,
    val date: String
)

class Hospital {
    private val patients = mutableListOf<Patient>()
    private val doctors = mutableListOf<Doctor>()
    private val appointments = mutableListOf<Appointment>()
    private var patientIdCounter = 1

    init {
        // Predefined doctors
        doctors.add(Doctor(1, "Dr. Sharma", "Cardiologist"))
        doctors.add(Doctor(2, "Dr. Patel", "Dermatologist"))
        doctors.add(Doctor(3, "Dr. Khan", "Orthopedic"))
    }

    fun addPatient(name: String, age: Int, disease: String) {
        val patient = Patient(patientIdCounter++, name, age, disease)
        patients.add(patient)
        println(" Patient added successfully with ID: ${patient.id}")
    }

    fun showPatients() {
        println("\n--- Patient List ---")
        if (patients.isEmpty()) {
            println("No patients found")
            return
        }
        patients.forEach {
            println("ID: ${it.id}, Name: ${it.name}, Age: ${it.age}, Disease: ${it.disease}")
        }
    }

    fun showDoctors() {
        println("\n--- Doctor List ---")
        doctors.forEach {
            println("ID: ${it.id}, Name: ${it.name}, Specialization: ${it.specialization}")
        }
    }

    fun bookAppointment(patientId: Int, doctorId: Int, date: String) {
        val patient = patients.find { it.id == patientId }
        val doctor = doctors.find { it.id == doctorId }

        if (patient == null) {
            println(" Patient not found")
            return
        }

        if (doctor == null) {
            println(" Doctor not found")
            return
        }

        val appointment = Appointment(patient, doctor, date)
        appointments.add(appointment)

        println(" Appointment booked successfully!")
        println("Patient: ${patient.name}, Doctor: ${doctor.name}, Date: $date")
    }

    fun showAppointments() {
        println("\n--- Appointments ---")
        if (appointments.isEmpty()) {
            println("No appointments scheduled")
            return
        }

        appointments.forEach {
            println("Patient: ${it.patient.name}, Doctor: ${it.doctor.name}, Date: ${it.date}")
        }
    }
}

fun main() {
    val hospital = Hospital()
    val scanner = Scanner(System.`in`)

    while (true) {
        println(
            """
            |====== HOSPITAL MANAGEMENT SYSTEM ======
            |1. Add Patient
            |2. View Patients
            |3. View Doctors
            |4. Book Appointment
            |5. View Appointments
            |6. Exit
            |Enter your choice:
            """.trimMargin()
        )

        when (scanner.nextInt()) {
            1 -> {
                print("Enter Name: ")
                val name = scanner.next()
                print("Enter Age: ")
                val age = scanner.nextInt()
                print("Enter Disease: ")
                val disease = scanner.next()
                hospital.addPatient(name, age, disease)
            }

            2 -> hospital.showPatients()
            3 -> hospital.showDoctors()

            4 -> {
                print("Enter Patient ID: ")
                val pid = scanner.nextInt()
                print("Enter Doctor ID: ")
                val did = scanner.nextInt()
                print("Enter Date (dd-mm-yyyy): ")
                val date = scanner.next()
                hospital.bookAppointment(pid, did, date)
            }

            5 -> hospital.showAppointments()

            6 -> {
                println("Exiting system...")
                break
            }

            else -> println(" Invalid choice")
        }
    }
}