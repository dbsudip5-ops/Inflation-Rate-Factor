package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.lifecycle.Observer

class MainActivity : AppCompatActivity() {

    private val viewModel: InflationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etOldPrice = findViewById<EditText>(R.id.etOldPrice)
        val etNewPrice = findViewById<EditText>(R.id.etNewPrice)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Observe LiveData from ViewModel
        viewModel.result.observe(this, Observer { resultText ->
            tvResult.text = resultText
        })

        btnCalculate.setOnClickListener {
            viewModel.calculateInflation(
                etOldPrice.text.toString(),
                etNewPrice.text.toString()
            )
        }
    }
}
