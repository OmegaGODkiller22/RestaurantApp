package cl.iplacex.restaurantapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import cl.iplacex.restaurantapp.model.CuentaMesa
import cl.iplacex.restaurantapp.model.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val formatoCLP: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
            maximumFractionDigits = 0
        }

    private val pastelChoclo = ItemMenu(nombre = "Pastel de Choclo", precio = 12_000)
    private val cazuela = ItemMenu(nombre = "Cazuela", precio = 10_000)
    private val cuentaMesa = CuentaMesa(mesa = 1, aceptaPropina = true)

    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var switchPropina: Switch
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        inicializarVistas()
        configurarEventos()
        actualizarTotales()
    }

    private fun inicializarVistas() {
        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvTotalComida = findViewById(R.id.tvTotalComida)
        switchPropina = findViewById(R.id.switchPropina)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
    }

    private fun configurarEventos() {
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarTotales()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        }

        etCantPastel.addTextChangedListener(watcher)
        etCantCazuela.addTextChangedListener(watcher)

        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarTotales()
        }
    }

    private fun actualizarTotales() {
        val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

        cuentaMesa.agregarItem(pastelChoclo, cantPastel)
        cuentaMesa.agregarItem(cazuela, cantCazuela)

        val subtotalPastel = pastelChoclo.precio * cantPastel
        val subtotalCazuela = cazuela.precio * cantCazuela

        tvSubtotalPastel.text = formatoCLP.format(subtotalPastel)
        tvSubtotalCazuela.text = formatoCLP.format(subtotalCazuela)
        tvTotalComida.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
        tvTotalFinal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
    }
}
