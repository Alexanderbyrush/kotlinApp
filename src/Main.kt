import kotlin.math.PI
import kotlin.math.sqrt

fun main() {
    val cabinaCuadrada = CabinaCuadrada(6, 50.0)
    val chozaRedonda = ChozaRedonda(3, 10.0)
    val torreRedonda = TorreRedonda(4, 15.5)

    with(cabinaCuadrada) {
        println("\nCabina Cuadrada\n===============")
        println("Capacidad: ${capacidad}")
        println("Material: ${materialConstruccion}")
        println("Área del piso: ${areaPiso()}")
    }

    with(chozaRedonda) {
        println("\nChoza Redonda\n=============")
        println("Material: ${materialConstruccion}")
        println("Capacidad: ${capacidad}")
        println("Área del piso: ${areaPiso()}")
        println("¿Tiene espacio? ${tieneEspacio()}")
        obtenerHabitacion()
        println("¿Tiene espacio? ${tieneEspacio()}")
        obtenerHabitacion() n¿¿
        println("Tamaño de alfombra: ${calcularLargoMaximoAlfombra()}")
    }

    with(torreRedonda) {
        println("\nTorre Redonda\n=============")
        println("Material: ${materialConstruccion}")
        println("Capacidad: ${capacidad}")
        println("Área del piso: ${areaPiso()}")
        println("Largo de Alfombra: ${calcularLargoMaximoAlfombra()}")
    }
}

abstract class Vivienda(private var residentes: Int) {
    abstract val materialConstruccion: String
    abstract val capacidad: Int

    abstract fun areaPiso(): Double

    fun tieneEspacio(): Boolean {
        return residentes < capacidad
    }

    fun obtenerHabitacion() {
        if (capacidad > residentes) {
            residentes++
            println("¡Obtuviste una habitación!")
        } else {
            println("Lo siento, está a capacidad y no quedan habitaciones.")
        }
    }
}

class CabinaCuadrada(residentes: Int, val longitud: Double) : Vivienda(residentes) {
    override val materialConstruccion = "Madera"
    override val capacidad = 6

    override fun areaPiso(): Double {
        return longitud * longitud
    }
}

open class ChozaRedonda(
    residentes: Int, val radio: Double) : Vivienda(residentes) {

    override val materialConstruccion = "Paja"
    override val capacidad = 4

    override fun areaPiso(): Double {
        return PI * radio * radio
    }

    fun calcularLargoMaximoAlfombra(): Double {
        return sqrt(2.0) * radio
    }
}

class TorreRedonda(
    residentes: Int,
    radio: Double,
    val pisos: Int = 2) : ChozaRedonda(residentes, radio) {

    override val materialConstruccion = "Piedra"

    override val capacidad = pisos * 4

    override fun areaPiso(): Double {
        return super.areaPiso() * pisos
    }
}