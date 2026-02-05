package com.example.temperature_converter
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.temperature_converter.R

class MainActivity : AppCompatActivity() {
    private lateinit var etTemp: EditText
    private lateinit var btnCtoF: Button
    private lateinit var btnFtoC: Button
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTemp = findViewById(R.id.etTemp)
        btnCtoF = findViewById(R.id.btnCtoF)
        btnFtoC = findViewById(R.id.btnFtoC)
        tvResult = findViewById(R.id.tvResult)

        btnCtoF.setOnClickListener {
            val tempStr = etTemp.text.toString()

            if (tempStr.isNotEmpty()) {
                val celsius = tempStr.toFloat()
                val fahrenheit = (celsius * 9 / 5) + 32
                tvResult.text = "Temperature in Fahrenheit: $fahrenheit"
            } else {
                tvResult.text = "Please enter a temperature"
            }
        }

        btnFtoC.setOnClickListener {
            val tempStr = etTemp.text.toString()

            if (tempStr.isNotEmpty()) {
                val fahrenheit = tempStr.toFloat()
                val celsius = (fahrenheit - 32) * 5 / 9
                tvResult.text = "Temperature in Celsius: $celsius"
            } else {
                tvResult.text = "Please enter a temperature"
            }
        }
    }
}
