package concesionaria

open class Vehiculo(open var marca: String, open var modelo: String, open var anio: Int) {
    init { println("Se ha creado: $marca $modelo ($anio)") }
    open var antiguedad: Int = 0
        get() = 2025 - anio

    constructor(marca: String, modelo: String) : this(marca, modelo, 2020)

    open fun imprimirInfo() {
        println("Vehículo: $marca $modelo ($anio) - Antigüedad: $antiguedad años")
    }
}

open class Auto(marca: String, modelo: String, anio: Int, var puertas: Int)
    : Vehiculo(marca, modelo, anio) {
    override fun imprimirInfo() {
        println("Auto: $marca $modelo ($anio) - Puertas: $puertas - Antigüedad: $antiguedad años")
    }
}

open class Moto(marca: String, modelo: String, anio: Int, var cilindrada: Int)
    : Vehiculo(marca, modelo, anio) {
    override fun imprimirInfo() {
        println("Moto: $marca $modelo ($anio) - ${cilindrada}cc - Antigüedad: $antiguedad años")
    }
}

