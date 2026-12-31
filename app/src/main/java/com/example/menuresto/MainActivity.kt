package com.example.menuresto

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
import com.example.menuresto.modelo.CuentaMesa
import com.example.menuresto.modelo.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val platoPastel = ItemMenu("Pastel de Choclo", "12000")
    private val platoCazuela = ItemMenu("Cazuela", "10000")
    private val cuentaMesa = CuentaMesa(mesa = 1)

    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
        maximumFractionDigits = 0
    }

    private lateinit var etCantPlato1: EditText
    private lateinit var etCantPlato2: EditText
    private lateinit var tvSubtotalPlato1: TextView
    private lateinit var tvSubtotalPlato2: TextView
    private lateinit var swPropina: Switch
    private lateinit var tvTotalSinPropina: TextView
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

        etCantPlato1 = findViewById(R.id.etCantPlato1)
        etCantPlato2 = findViewById(R.id.etCantPlato2)
        tvSubtotalPlato1 = findViewById(R.id.tvSubtotalPlato1)
        tvSubtotalPlato2 = findViewById(R.id.tvSubtotalPlato2)
        swPropina = findViewById(R.id.swPropina)
        tvTotalSinPropina = findViewById(R.id.tvTotalSinPropina)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarCalculos()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        etCantPlato1.addTextChangedListener(textWatcher)
        etCantPlato2.addTextChangedListener(textWatcher)

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarCalculos()
        }

        actualizarCalculos()
    }

    private fun actualizarCalculos() {
        val cant1 = etCantPlato1.text.toString().toIntOrNull() ?: 0
        val cant2 = etCantPlato2.text.toString().toIntOrNull() ?: 0

        cuentaMesa.limpiarItems()
        if (cant1 > 0) cuentaMesa.agregarItem(platoPastel, cant1)
        if (cant2 > 0) cuentaMesa.agregarItem(platoCazuela, cant2)

        val subtotal1 = cant1 * (platoPastel.precio.toIntOrNull() ?: 0)
        val subtotal2 = cant2 * (platoCazuela.precio.toIntOrNull() ?: 0)

        tvSubtotalPlato1.text = formatoCLP.format(subtotal1)
        tvSubtotalPlato2.text = formatoCLP.format(subtotal2)
        tvTotalSinPropina.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
        tvTotalFinal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
    }
}
