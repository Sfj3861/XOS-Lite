package com.safj3861.xoslite

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val background = Color.rgb(13, 17, 27)
    private val surface = Color.rgb(25, 32, 47)
    private val accent = Color.rgb(91, 145, 255)
    private val primaryText = Color.rgb(240, 244, 255)
    private val secondaryText = Color.rgb(165, 178, 202)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = background
        window.navigationBarColor = background
        showHome()
    }

    private fun baseScreen(title: String, subtitle: String? = null): LinearLayout {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(20))
            setBackgroundColor(background)
            layoutParams = ViewGroup.LayoutParams(-1, -1)
        }
        root.addView(TextView(this).apply {
            text = title
            textSize = 28f
            setTextColor(primaryText)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        })
        root.addView(label(subtitle ?: "").apply {
            if (subtitle == null) visibility = View.GONE
            setPadding(0, dp(5), 0, dp(18))
        })
        setContentView(root)
        return root
    }

    private fun showHome() {
        val layout = baseScreen("XOS Lite", "Un entorno ligero sobre Android · Preview 0.1.0")
        layout.addView(TextView(this).apply {
            text = "Bienvenido"
            textSize = 21f
            setTextColor(primaryText)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            setPadding(0, dp(10), 0, dp(4))
        })
        layout.addView(label("Tu espacio. Tus aplicaciones. Tu XOS."))

        val grid = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(20), 0, 0)
        }
        val rows = listOf(
            listOf("📁  Archivos" to { showFiles() }, "📝  Notas" to { showNotes() }),
            listOf("🧮  Calculadora" to { showCalculator() }, "🛍️  X Store" to { showStore() }),
            listOf("⚙️  Ajustes" to { showSettings() })
        )
        rows.forEach { row ->
            val line = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            row.forEach { item ->
                line.addView(appTile(item.first, item.second), LinearLayout.LayoutParams(0, dp(112), 1f).apply {
                    setMargins(0, 0, dp(10), dp(10))
                })
            }
            if (row.size == 1) line.addView(View(this), LinearLayout.LayoutParams(0, dp(112), 1f))
            grid.addView(line)
        }
        layout.addView(grid)
        layout.addView(TextView(this).apply {
            text = "XOS Lite 0.1 · Proyecto experimental"
            textSize = 12f
            setTextColor(secondaryText)
            gravity = Gravity.CENTER
            setPadding(0, dp(18), 0, 0)
        })
    }

    private fun showNotes() {
        val layout = baseScreen("Notas", "Tus notas se guardan localmente en este dispositivo.")
        val editor = EditText(this).apply {
            setTextColor(primaryText)
            setHintTextColor(secondaryText)
            hint = "Escribe algo..."
            textSize = 16f
            gravity = Gravity.TOP or Gravity.START
            setPadding(dp(14), dp(14), dp(14), dp(14))
            setBackgroundColor(surface)
            setText(getPreferences(MODE_PRIVATE).getString("note_text", ""))
            minLines = 10
        }
        layout.addView(editor, LinearLayout.LayoutParams(-1, 0, 1f))
        layout.addView(actionButton("Guardar nota") {
            getPreferences(MODE_PRIVATE).edit().putString("note_text", editor.text.toString()).apply()
            Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show()
        })
        layout.addView(backButton())
    }

    private fun showCalculator() {
        val layout = baseScreen("Calculadora", "Operaciones básicas")
        val first = numberInput("Primer número")
        val second = numberInput("Segundo número")
        val result = label("Resultado: —").apply {
            textSize = 20f
            setTextColor(primaryText)
            setPadding(0, dp(20), 0, dp(20))
        }
        layout.addView(first)
        layout.addView(second)
        layout.addView(result)
        val operations = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val ops: List<Pair<String, (Double, Double) -> Double>> = listOf(
            "+" to { a, b -> a + b },
            "−" to { a, b -> a - b },
            "×" to { a, b -> a * b },
            "÷" to { a, b -> if (b == 0.0) Double.NaN else a / b }
        )
        ops.forEach { (symbol, operation) ->
            operations.addView(actionButton(symbol) {
                val a = first.text.toString().toDoubleOrNull()
                val b = second.text.toString().toDoubleOrNull()
                if (a == null || b == null) result.text = "Introduce dos números válidos."
                else {
                    val value = operation(a, b)
                    result.text = if (value.isNaN()) "No se puede dividir entre cero." else "Resultado: $value"
                }
            }, LinearLayout.LayoutParams(0, dp(52), 1f).apply { setMargins(0, 0, dp(6), 0) })
        }
        layout.addView(operations)
        layout.addView(backButton())
    }

    private fun showStore() {
        val layout = baseScreen("X Store", "Centro de aplicaciones de XOS")
        layout.addView(cardText("La tienda está en construcción.\n\nEn esta versión todavía no hay catálogo remoto, cuentas ni instalaciones XPS. Esta pantalla será la base de la futura tienda."))
        layout.addView(space(12))
        layout.addView(label("Próximamente"))
        listOf("Catálogo de aplicaciones", "Búsqueda y categorías", "Instalación de paquetes .xps", "Actualizaciones y biblioteca").forEach {
            layout.addView(label("•  $it"))
        }
        layout.addView(backButton())
    }

    private fun showFiles() {
        val layout = baseScreen("Archivos", "Selector de documentos de Android")
        layout.addView(cardText("XOS Lite todavía no incluye un explorador propio. Puedes abrir un documento usando el selector seguro del sistema Android."))
        layout.addView(actionButton("Abrir documento") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
            }
            startActivityForResult(intent, REQUEST_OPEN_DOCUMENT)
        })
        layout.addView(backButton())
    }

    @Deprecated("Kept for compatibility with the initial document picker implementation")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_OPEN_DOCUMENT && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data
            Toast.makeText(this, uri?.lastPathSegment ?: "Documento seleccionado", Toast.LENGTH_LONG).show()
        }
    }

    private fun showSettings() {
        val layout = baseScreen("Ajustes", "Información de esta versión")
        layout.addView(cardText("XOS Lite\nVersión: 0.1.0 Preview\nPlataforma: Android\nPaquetes: XPS (en desarrollo)\nRuntimes Python y JavaScript: no incluidos"))
        layout.addView(space(12))
        layout.addView(label("Esta versión funciona como una aplicación Android. No sustituye el sistema Android ni sus servicios."))
        layout.addView(backButton())
    }

    private fun appTile(title: String, onClick: () -> Unit) = Button(this).apply {
        text = title
        textSize = 15f
        isAllCaps = false
        setTextColor(primaryText)
        setBackgroundTintList(android.content.res.ColorStateList.valueOf(surface))
        setOnClickListener { onClick() }
    }

    private fun actionButton(title: String, onClick: () -> Unit) = Button(this).apply {
        text = title
        isAllCaps = false
        setTextColor(Color.WHITE)
        setBackgroundTintList(android.content.res.ColorStateList.valueOf(accent))
        setOnClickListener { onClick() }
    }

    private fun backButton() = actionButton("←  Inicio") { showHome() }

    private fun label(value: String) = TextView(this).apply {
        text = value
        textSize = 14f
        setTextColor(secondaryText)
        setPadding(0, dp(6), 0, dp(6))
    }

    private fun cardText(value: String) = TextView(this).apply {
        text = value
        textSize = 15f
        setTextColor(primaryText)
        setPadding(dp(16), dp(16), dp(16), dp(16))
        setBackgroundColor(surface)
    }

    private fun numberInput(hintText: String) = EditText(this).apply {
        hint = hintText
        inputType = android.text.InputType.TYPE_CLASS_NUMBER or
            android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL or
            android.text.InputType.TYPE_NUMBER_FLAG_SIGNED
        setTextColor(primaryText)
        setHintTextColor(secondaryText)
        setPadding(dp(12), dp(8), dp(12), dp(8))
        setBackgroundColor(surface)
    }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(height))
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    companion object {
        private const val REQUEST_OPEN_DOCUMENT = 1001
    }
}
