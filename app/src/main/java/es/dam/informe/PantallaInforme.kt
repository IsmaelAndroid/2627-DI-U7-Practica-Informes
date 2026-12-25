package es.dam.informe

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.io.File

/*
 * El informe: filtros, cabecera, tabla, total, gráfico y PDF.
 * NO hace falta tocar este fichero: aquí se usan tus cinco funciones.
 */

@Composable
fun PantallaInforme(nivel: Nivel) {
    val categorias = nivel.datos.map { it.categoria }.distinct()
    var categoria by remember { mutableStateOf(categorias.first()) }
    val contexto = LocalContext.current
    var aviso by remember { mutableStateOf("") }

    // Primero se filtra y después se calcula, UNA sola vez: la pantalla y el PDF usan el mismo total
    val filas = nivel.filtrar(nivel.datos, categoria)
    val total = nivel.total(filas)

    OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = Color.White)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                categorias.forEach {
                    FilterChip(selected = it == categoria, onClick = { categoria = it; aviso = "" }, label = { Text(it) })
                }
            }
            Text(nivel.cabecera(categoria), style = MaterialTheme.typography.titleMedium)
            filas.forEach { Renglon(it.concepto, euros(it.importe)) }
            HorizontalDivider()
            Renglon("Total (${filas.size} filas)", euros(total), FontWeight.Bold)

            Text("Reparto por categoría", style = MaterialTheme.typography.titleSmall)
            Grafico(nivel, categorias)

            Text("Así queda el PDF", style = MaterialTheme.typography.titleSmall)
            val hoja = remember(categoria) {
                Bitmap.createBitmap(ANCHO_A4, 240, Bitmap.Config.ARGB_8888)
                    .also { pintarHoja(android.graphics.Canvas(it), nivel, categoria, filas, total) }
            }
            Image(
                hoja.asImageBitmap(), contentDescription = "Vista previa del PDF", contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxWidth().border(1.dp, Color.Gray),
            )
            Button(onClick = { aviso = guardarPdf(contexto, nivel, categoria, filas, total) }) { Text("Guardar PDF") }
            if (aviso.isNotEmpty()) Text(aviso)
        }
    }
}

@Composable
private fun Renglon(izquierda: String, derecha: String, peso: FontWeight? = null) {
    Row(Modifier.fillMaxWidth()) {
        Text(izquierda, Modifier.weight(1f), fontWeight = peso)
        Text(derecha, fontWeight = peso)
    }
}

@Composable
private fun Grafico(nivel: Nivel, categorias: List<String>) {
    val sumas = categorias.map { c -> nivel.datos.filter { it.categoria == c }.sumOf { it.importe } }
    val maximo = sumas.max()
    val descripcion = categorias.zip(sumas).joinToString { (c, s) -> "$c: ${euros(s)}" }
    val color = MaterialTheme.colorScheme.primary
    Canvas(Modifier.fillMaxWidth().height(90.dp).semantics { contentDescription = descripcion }) {
        val hueco = size.width / sumas.size
        sumas.forEachIndexed { i, valor ->
            val alto = nivel.altura(valor, maximo, size.height)
            drawRect(color, Offset(hueco * (i + 0.25f), size.height - alto), Size(hueco / 2, alto))
        }
    }
    Row(Modifier.fillMaxWidth()) {
        categorias.zip(sumas).forEach { (c, s) ->
            Text("$c\n${euros(s)}", Modifier.weight(1f), textAlign = TextAlign.Center, style = MaterialTheme.typography.bodySmall)
        }
    }
}

private const val ANCHO_A4 = 595
private const val ALTO_A4 = 842

/** Dibuja el informe en una hoja: la misma para la vista previa y para el PDF. */
private fun pintarHoja(hoja: android.graphics.Canvas, nivel: Nivel, categoria: String, filas: List<Fila>, total: Double) {
    hoja.drawColor(android.graphics.Color.WHITE)
    val boli = Paint(Paint.ANTI_ALIAS_FLAG).apply { textSize = 17f; typeface = Typeface.DEFAULT_BOLD }
    var y = 36f
    hoja.drawText(nivel.cabecera(categoria), 40f, y, boli)
    boli.typeface = Typeface.DEFAULT
    filas.forEach {
        y += 25f
        hoja.drawText(it.concepto, 40f, y, boli)
        hoja.drawText(euros(it.importe), 440f, y, boli)
    }
    hoja.drawLine(40f, y + 10f, 555f, y + 10f, boli)
    boli.typeface = Typeface.DEFAULT_BOLD
    nivel.pdf(hoja, total, y + 34f, boli)
}

private fun guardarPdf(contexto: Context, nivel: Nivel, categoria: String, filas: List<Fila>, total: Double): String {
    val documento = PdfDocument()
    val pagina = documento.startPage(PdfDocument.PageInfo.Builder(ANCHO_A4, ALTO_A4, 1).create())
    pintarHoja(pagina.canvas, nivel, categoria, filas, total)
    documento.finishPage(pagina)
    val fichero = File(contexto.filesDir, "informe.pdf")
    fichero.outputStream().use { documento.writeTo(it) }
    documento.close()
    return "Guardado: ${fichero.name} (${fichero.length()} bytes)"
}
