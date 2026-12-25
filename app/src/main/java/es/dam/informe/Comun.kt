package es.dam.informe

import android.graphics.Canvas
import android.graphics.Paint
import java.util.Locale

/*
 * Piezas comunes a los tres niveles. NO hace falta tocar este fichero.
 */

/** Una fila del informe. */
data class Fila(val concepto: String, val categoria: String, val importe: Double)

/** Escribe un número como dinero: euros(12.5) da «12,50 €». */
fun euros(cantidad: Double): String = String.format(Locale.forLanguageTag("es-ES"), "%.2f €", cantidad)

/** Un nivel de la práctica: sus datos y las cinco funciones que escribes tú. */
class Nivel(
    val nombre: String,
    val datos: List<Fila>,
    val cabecera: (categoria: String) -> String,
    val filtrar: (filas: List<Fila>, categoria: String) -> List<Fila>,
    val total: (filas: List<Fila>) -> Double,
    val altura: (valor: Double, maximo: Double, alto: Float) -> Float,
    val pdf: (hoja: Canvas, total: Double, y: Float, boli: Paint) -> Unit,
)
