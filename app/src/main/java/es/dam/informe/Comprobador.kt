package es.dam.informe

import android.graphics.Canvas
import android.graphics.Paint
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.abs

/*
 * Prueba tus cinco funciones con datos conocidos y dice cuáles están bien.
 * NO hace falta tocar este fichero.
 */

private data class Resultado(val nombre: String, val bien: Boolean, val detalle: String)

/** Una hoja falsa que apunta lo que se escribe en ella. */
private class HojaEspia : Canvas() {
    val escrito = mutableListOf<String>()
    override fun drawText(text: String, x: Float, y: Float, paint: Paint) { escrito += text }
}

private fun revisar(nivel: Nivel): List<Resultado> {
    val categorias = nivel.datos.map { it.categoria }.distinct()
    val cabeceras = categorias.map { nivel.cabecera(it) }
    val filtroBien = categorias.all { c -> nivel.filtrar(nivel.datos, c) == nivel.datos.filter { it.categoria == c } }
    val quedan = nivel.filtrar(nivel.datos, categorias[0]).size
    val suma = nivel.datos.sumOf { it.importe }
    val total = nivel.total(nivel.datos)
    val mitad = nivel.altura(50.0, 100.0, 200f)
    val entera = nivel.altura(100.0, 100.0, 200f)
    val hoja = HojaEspia().also { nivel.pdf(it, 12.5, 100f, Paint()) }

    return listOf(
        Resultado("1 · Cabecera", cabeceras.zip(categorias).all { (t, c) -> c in t && t.any(Char::isDigit) },
            if (cabeceras[0].isBlank()) "está vacía" else "tiene que decir la categoría y la fecha"),
        Resultado("2 · Filtro", filtroBien, "${categorias[0]}: salen $quedan filas y tienen que ser " +
            nivel.datos.count { it.categoria == categorias[0] }),
        Resultado("3 · Total", abs(total - suma) < 0.001, "todas las filas: sale ${euros(total)} y tiene que dar ${euros(suma)}"),
        Resultado("4 · Gráfico", abs(mitad - 100f) < 0.5f && abs(entera - 200f) < 0.5f,
            "la mitad del máximo mide ${mitad.toInt()} de 200 y tiene que medir 100"),
        Resultado("5 · PDF", hoja.escrito.any { euros(12.5) in it },
            if (hoja.escrito.isEmpty()) "no se escribe el total en la hoja" else "se escribe «${hoja.escrito.joinToString()}»"),
    )
}

@Composable
fun Comprobador(nivel: Nivel) {
    val resultados = remember { revisar(nivel) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("Comprobador: ${resultados.count { it.bien }} de 5", style = MaterialTheme.typography.titleMedium)
            resultados.forEach {
                Text((if (it.bien) "✅ " else "❌ ") + it.nombre)
                if (!it.bien) Text(it.detalle, Modifier.padding(start = 26.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
