package concesionaria

abstract class Motor {
    abstract val tipo: String
    abstract fun encender()
}

class MotorGasolina : Motor() {
    override val tipo = "Gasolina"
    override fun encender() = println("Motor a $tipo encendido: brum brum!")
}

class MotorElectrico : Motor() {
    override val tipo = "Eléctrico"
    override fun encender() = println("Motor $tipo encendido: zzzzz...")
}
