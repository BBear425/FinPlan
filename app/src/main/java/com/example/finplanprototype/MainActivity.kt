package com.example.finplanprototype

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etNominal: EditText
    private lateinit var etInflation: EditText
    private lateinit var etMonths: EditText
    private lateinit var btnCalculate: Button
    private lateinit var tvResult: TextView
    private lateinit var tvMonthlyBreakdown: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupCalculateButton()
    }

    private fun initViews() {
        etNominal = findViewById(R.id.etNominal)
        etInflation = findViewById(R.id.etInflation)
        etMonths = findViewById(R.id.etMonths)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvResult = findViewById(R.id.tvResult)
        tvMonthlyBreakdown = findViewById(R.id.tvMonthlyBreakdown)

        // Set default values untuk screenshot
        etNominal.setText("1000000")
        etInflation.setText("5")
        etMonths.setText("12")
    }

    private fun setupCalculateButton() {
        btnCalculate.setOnClickListener {
            calculateInflation()
        }
    }

    private fun calculateInflation() {
        try {
            val nominal = etNominal.text.toString().toDouble()
            val inflationRate = etInflation.text.toString().toDouble() / 100
            val months = etMonths.text.toString().toInt()

            val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

            // Hitung nilai riil
            val realValue = nominal / Math.pow(1 + inflationRate, months.toDouble() / 12)
            val difference = nominal - realValue
            val percentageDiff = (difference / nominal) * 100

            // Tampilkan hasil utama
            tvResult.text = """
                💰 Hasil Perhitungan Inflasi:
                
                Nilai Awal: ${formatter.format(nominal)}
                Nilai Riil: ${formatter.format(realValue)}
                Penurunan: ${formatter.format(difference)}
                Persentase: ${String.format("%.2f", percentageDiff)}%
                
                ⏰ Periode: $months bulan
                📈 Inflasi: ${etInflation.text}% per tahun
            """.trimIndent()

            // Tampilkan breakdown bulanan
            val monthlyBreakdown = buildString {
                append("📊 Breakdown Bulanan:\n\n")
                for (month in 1..months) {
                    val monthlyValue = nominal / Math.pow(1 + inflationRate, month.toDouble() / 12)
                    append("Bulan $month: ${formatter.format(monthlyValue)}\n")
                }
            }
            tvMonthlyBreakdown.text = monthlyBreakdown

        } catch (e: Exception) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show()
        }
    }
}
