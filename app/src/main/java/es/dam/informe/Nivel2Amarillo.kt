package es.dam.informe

import android.graphics.Canvas
import android.graphics.Paint

/* ═══════════════════════════════════════════════════════════════════
 *  🟡 NIVEL AMARILLO · Sigue los pasos                   (15 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas en otro informe: las ventas de una cafetería.
 *  Ahora no tienes la solución, sino LOS PASOS para llegar a ella.
 *  Si te atascas, mira cómo quedó el mismo número en el nivel verde.
 */

val datosAmarillo = listOf(
    Fila("Café", "Bebidas", 120.00),
    Fila("Zumo", "Bebidas", 45.50),
    Fila("Tortilla", "Bocadillos", 98.00),
    Fila("Jamón", "Bocadillos", 76.50),
    Fila("Napolitana", "Dulces", 54.00),
    Fila("Rosquilla", "Dulces", 23.40),
)

// ───────────────────────────────────────────────────────────────────
//  🟡 1 · CABECERA
//  PASOS:
//    1. Cambia el texto que hay entre comillas por: Ventas de la cafetería
//    2. Sin cerrar las comillas, añade la categoría: $categoria
//    3. Termina con el mes y el año, y cierra las comillas.
// ───────────────────────────────────────────────────────────────────
fun amarilloCabecera(categoria: String): String {
    return "Ventas"
}

// ───────────────────────────────────────────────────────────────────
//  🟡 2 · FILTRO
//  PASOS:
//    1. Detrás de filas, escribe .filter y abre unas llaves { }
//    2. Dentro de las llaves, escribe la categoría de cada fila: it.categoria
//    3. Compárala con categoria usando dos iguales: ==
// ───────────────────────────────────────────────────────────────────
fun amarilloFiltrar(filas: List<Fila>, categoria: String): List<Fila> {
    return filas
}

// ───────────────────────────────────────────────────────────────────
//  🟡 3 · TOTAL
//  PASOS:
//    1. Borra el 0.0 y escribe filas en su lugar.
//    2. Detrás, escribe .sumOf y abre unas llaves { }
//    3. Dentro de las llaves, el dato que quieres sumar de cada fila:
//       su importe. Se escribe igual que la categoría del paso anterior,
//       con it. delante.
// ───────────────────────────────────────────────────────────────────
fun amarilloTotal(filas: List<Fila>): Double {
    return 0.0
}

// ───────────────────────────────────────────────────────────────────
//  🟡 4 · GRÁFICO
//  PASOS:
//    1. Borra alto y escribe, entre paréntesis, valor dividido entre maximo.
//    2. Detrás del paréntesis, escribe .toFloat() para cambiar el tipo.
//    3. Multiplica todo por alto.
// ───────────────────────────────────────────────────────────────────
fun amarilloAltura(valor: Double, maximo: Double, alto: Float): Float {
    return alto
}

// ───────────────────────────────────────────────────────────────────
//  🟡 5 · PDF
//  PASOS:
//    1. Entre las llaves de la función, escribe hoja.drawText( )
//    2. Lo primero, el texto entre comillas: Total: ${euros(total)}
//    3. Después, separados por comas: 40f, y, boli
// ───────────────────────────────────────────────────────────────────
fun amarilloPdf(hoja: Canvas, total: Double, y: Float, boli: Paint) {
}
