package concesionaria

// Interfaz: cualquier vehículo que pueda conducirse
interface Conducible {
    fun conducir()
}

// Clase Auto con motor
class AutoConMotor(
    marca: String,
    modelo: String,
    anio: Int,
    puertas: Int,
    private val motor: Motor
) : Auto(marca, modelo, anio, puertas), Conducible {

    override fun conducir() {
        motor.encender()
        println("Conduciendo auto $marca $modelo...")
    }
}

// Clase Moto con motor
class MotoConMotor(
    marca: String,
    modelo: String,
    anio: Int,
    cilindrada: Int,
    private val motor: Motor
) : Moto(marca, modelo, anio, cilindrada), Conducible {

    override fun conducir() {
        motor.encender()
        println("Conduciendo moto $marca $modelo...")
    }
}
