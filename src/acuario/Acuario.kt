package acuario

import kotlin.math.PI
open class Acuario(
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {
    open val forma: String = "rectángulo"

    open var volumen: Int
        get() = (ancho * alto * largo) / 1000
        set(valor) {
            alto = ((valor * 1000.0) / (ancho * largo)).toInt()
        }

    open var agua: Double = 0.0
        get() = volumen * 0.9

    init {
        println("Inicializando acuario...")
    }

    fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm  Largo: $largo cm  Alto: $alto cm")
        println("Volumen: $volumen l  Agua: $agua l (${agua / volumen * 100.0}% lleno)")
        println("----")
    }
}

// Constructor secundario
@Suppress("FunctionName")
fun Acuario(numeroDePeces: Int) = Acuario().apply {
    val tanque = numeroDePeces * 2000 * 1.1
    alto = (tanque / (largo * ancho)).toInt()
}

// Subclase
class TanqueTorre(
    override var alto: Int,
    var diametro: Int
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {

    override val forma: String = "cilindro"

    override var volumen: Int
        get() = ((ancho / 2.0) * (largo / 2.0) * alto / 1000.0 * PI).toInt()
        set(valor) {
            val r1 = ancho / 2.0
            val r2 = largo / 2.0
            alto = (((valor * 1000.0) / PI) / (r1 * r2)).toInt()
        }

    override var agua: Double = volumen * 0.8
}
