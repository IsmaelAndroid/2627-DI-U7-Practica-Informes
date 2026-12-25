package es.dam.informe

import android.graphics.Canvas
import android.graphics.Paint

/* ═══════════════════════════════════════════════════════════════════
 *  🔴 NIVEL ROJO · Escríbelo tú                          (20 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Los mismos 5 conceptos con las ventas de una tienda de videojuegos,
 *  pero ahora solo tienes PISTAS.
 *
 *  ✍️ Escribe el código a mano, letra a letra: sin copiar y pegar.
 *  Donde pone «borra esta línea», bórrala entera y escribe la tuya.
 */

val datosRojo = listOf(
    Fila("Carreras", "Juegos", 59.90),
    Fila("Aventuras", "Juegos", 49.90),
    Fila("Mando azul", "Mandos", 64.95),
    Fila("Mando rojo", "Mandos", 64.95),
    Fila("Cascos con cable", "Cascos", 29.90),
    Fila("Cascos sin cable", "Cascos", 89.00),
)

// ───────────────────────────────────────────────────────────────────
//  🔴 1 · CABECERA
//  💡 PISTA: quien lea la hoja impresa, ¿qué tres cosas necesita saber?
//  💡 PISTA: una de ellas cambia según lo que pulse el usuario.
// ───────────────────────────────────────────────────────────────────
fun rojoCabecera(categoria: String): String {
    return "" // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 2 · FILTRO
//  💡 PISTA: de todas las filas, quédate solo con las de esa categoría.
//  💡 PISTA: comparar no es lo mismo que guardar: ¿cuántos iguales son?
// ───────────────────────────────────────────────────────────────────
fun rojoFiltrar(filas: List<Fila>, categoria: String): List<Fila> {
    return emptyList() // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 3 · TOTAL
//  💡 PISTA: hay una función de las listas que suma. ¿Qué dato le pides?
// ───────────────────────────────────────────────────────────────────
fun rojoTotal(filas: List<Fila>): Double {
    return 0.0 // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 4 · GRÁFICO
//  💡 PISTA: si una barra vale la mitad que la mayor, mide la mitad.
//  💡 PISTA: es una división y una multiplicación.
//  💡 PISTA: valor y maximo son Double, pero hay que devolver un Float.
// ───────────────────────────────────────────────────────────────────
fun rojoAltura(valor: Double, maximo: Double, alto: Float): Float {
    return 0f // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 5 · PDF
//  Que en la hoja salga el total, a 40f del borde izquierdo.
//  💡 PISTA: ¿sobre qué escribes? ¿Con qué? ¿Qué? ¿Y dónde?
//  💡 PISTA: no sumes otra vez. El total ya te llega hecho.
//  💡 PISTA: para que salga con el símbolo del euro, mira Comun.kt.
// ───────────────────────────────────────────────────────────────────
fun rojoPdf(hoja: Canvas, total: Double, y: Float, boli: Paint) {
    // ✍️ escribe aquí tu línea
}
