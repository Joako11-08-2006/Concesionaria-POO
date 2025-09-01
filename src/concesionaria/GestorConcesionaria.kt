package concesionaria

class GestorConcesionaria {
    private val vehiculos = mutableListOf<Vehiculo>()

    fun agregarVehiculo(v: Vehiculo) {
        vehiculos.add(v)
        println("Agregado: ${v.marca} ${v.modelo}")
    }

    fun mostrarInventario() {
        println("\n=== Inventario ===")
        vehiculos.forEach { it.imprimirInfo() }
    }

    fun testDrive(c: Conducible) {
        println("\n=== Test Drive ===")
        c.conducir()
    }
}
