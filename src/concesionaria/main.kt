package concesionaria

fun main() {
    println("=== Concesionaria Demo ===\n")

    // Creamos vehículos con motor
    val auto1 = AutoConMotor("Toyota", "Corolla", 2022, 4, MotorGasolina())
    val moto1 = MotoConMotor("Yamaha", "MT-07", 2023, 689, MotorGasolina())
    val auto2 = AutoConMotor("Tesla", "Model 3", 2024, 4, MotorElectrico())

    // Creamos la concesionaria
    val concesionaria = GestorConcesionaria()

    // Agregamos los vehículos
    concesionaria.agregarVehiculo(auto1)
    concesionaria.agregarVehiculo(moto1)
    concesionaria.agregarVehiculo(auto2)

    // Mostramos inventario
    concesionaria.mostrarInventario()

    // Probamos test drives
    concesionaria.testDrive(auto1)
    concesionaria.testDrive(moto1)
    concesionaria.testDrive(auto2)
}
