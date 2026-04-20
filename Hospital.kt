data class Patient(val id: Int, val name: String, val disease: String)

fun main() {
    val patients = mutableListOf<Patient>()

    while (true) {
        println("\n--- Hospital Management System ---")
        println("1. Add Patient")
        println("2. View Patients")
        println("3. Search Patient")
        println("4. Delete Patient")
        println("5. Exit")
        print("Enter choice: ")

        when (readLine()?.toIntOrNull()) {

            1 -> {
                print("Enter ID: ")
                val id = readLine()?.toIntOrNull() ?: 0

                print("Enter Name: ")
                val name = readLine().toString()

                print("Enter Disease: ")
                val disease = readLine().toString()

                patients.add(Patient(id, name, disease))
                println("Patient added successfully!")
            }

            2 -> {
                println("\nPatient List:")
                if (patients.isEmpty()) {
                    println("No patients found.")
                } else {
                    patients.forEach {
                        println("ID: ${it.id}, Name: ${it.name}, Disease: ${it.disease}")
                    }
                }
            }

            3 -> {
                print("Enter Patient ID to search: ")
                val searchId = readLine()?.toIntOrNull()

                val patient = patients.find { it.id == searchId }

                if (patient != null) {
                    println("Found: ${patient.name}, Disease: ${patient.disease}")
                } else {
                    println("Patient not found.")
                }
            }

            4 -> {
                print("Enter Patient ID to delete: ")
                val deleteId = readLine()?.toIntOrNull()

                val removed = patients.removeIf { it.id == deleteId }

                if (removed) {
                    println("Patient deleted.")
                } else {
                    println("Patient not found.")
                }
            }

            5 -> {
                println("Exiting...")
                return
            }

            else -> println("Invalid choice!")
        }
    }
}