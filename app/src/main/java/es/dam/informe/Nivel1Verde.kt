package es.dam.informe

import android.graphics.Canvas
import android.graphics.Paint

/* ═══════════════════════════════════════════════════════════════════
 *  🟢 NIVEL VERDE · Copia, pega y mira qué cambia        (10 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Al informe de los gastos de una casa le faltan 5 cosas.
 *  La solución de cada una está en el comentario:
 *
 *    1. Lee qué falla y ejecuta la app para verlo.
 *    2. Copia el código de la SOLUCIÓN (sin las barras //).
 *    3. Pégalo donde te dice, ejecuta y mira el Comprobador.
 */

val datosVerde = listOf(
    Fila("Supermercado", "Comida", 82.50),
    Fila("Panadería", "Comida", 12.00),
    Fila("Luz", "Casa", 64.30),
    Fila("Agua", "Casa", 28.90),
    Fila("Cine", "Ocio", 16.00),
    Fila("Concierto", "Ocio", 35.00),
)

// ───────────────────────────────────────────────────────────────────
//  🟢 1 · CABECERA
//  QUÉ FALLA: solo pone «Informe». No se sabe de qué es ni de cuándo.
//  LA REGLA:  la cabecera dice qué es, qué filtro lleva y la fecha.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return "Gastos de casa · Solo $categoria · Enero de 2027"
//
//  $categoria se cambia solo por la categoría que elige el usuario.
// ───────────────────────────────────────────────────────────────────
fun verdeCabecera(categoria: String): String {
    return "Informe"
}

// ───────────────────────────────────────────────────────────────────
//  🟢 2 · FILTRO
//  QUÉ FALLA: pulses la categoría que pulses, salen todas las filas.
//  LA REGLA:  filter se queda solo con las filas que cumplen algo.
//             it es cada fila.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return filas.filter { it.categoria == categoria }
// ───────────────────────────────────────────────────────────────────
fun verdeFiltrar(filas: List<Fila>, categoria: String): List<Fila> {
    return filas
}

// ───────────────────────────────────────────────────────────────────
//  🟢 3 · TOTAL
//  QUÉ FALLA: el total siempre es 0,00 €.
//  LA REGLA:  sumOf suma un dato de todas las filas.
//             Primero se filtra y luego se suma.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return filas.sumOf { it.importe }
// ───────────────────────────────────────────────────────────────────
fun verdeTotal(filas: List<Fila>): Double {
    return 0.0
}

// ───────────────────────────────────────────────────────────────────
//  🟢 4 · GRÁFICO
//  QUÉ FALLA: las tres barras miden lo mismo, así que el gráfico miente.
//  LA REGLA:  altura de la barra = valor / máximo x alto del gráfico.
//             La más alta ocupa todo el alto; las demás, en proporción.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return (valor / maximo).toFloat() * alto
// ───────────────────────────────────────────────────────────────────
fun verdeAltura(valor: Double, maximo: Double, alto: Float): Float {
    return alto
}

// ───────────────────────────────────────────────────────────────────
//  🟢 5 · PDF
//  QUÉ FALLA: en la hoja del PDF no sale el total.
//  LA REGLA:  drawText escribe en la hoja. Necesita cuatro cosas:
//             el texto, la x, la y, y el boli.
//
//  ✅ SOLUCIÓN · pega esta línea dentro de la función, entre las llaves:
//
//    hoja.drawText("Total: ${euros(total)}", 40f, y, boli)
//
//  No se vuelve a sumar: el total llega ya calculado, el mismo que
//  sale en la pantalla.
// ───────────────────────────────────────────────────────────────────
fun verdePdf(hoja: Canvas, total: Double, y: Float, boli: Paint) {
}
