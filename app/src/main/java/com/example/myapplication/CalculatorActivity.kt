package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CalculatorActivity : AppCompatActivity() {
    private lateinit var calculator: Calculator
    private lateinit var displayText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculator)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        calculator = Calculator()
        displayText = findViewById(R.id.textview_display)
        val numberButtons = listOf(
            R.id.button_0,
            R.id.button_1,
            R.id.button_2,
            R.id.button_3,
            R.id.button_4,
            R.id.button_5,
            R.id.button_6,
            R.id.button_7,
            R.id.button_8,
            R.id.button_9
        )
        for (id in numberButtons) {
            val button = findViewById<Button>(id)
            button.setOnClickListener {
                calculator.inputNumber(button.text.toString())
                updateDisplay()
            }
        }
        findViewById<Button>(R.id.button_eq).setOnClickListener { onOperatorClicked("+") }
        findViewById<Button>(R.id.button_minus).setOnClickListener { onOperatorClicked("-") }
        findViewById<Button>(R.id.button_multiply).setOnClickListener { onOperatorClicked("x") }
        findViewById<Button>(R.id.button_div).setOnClickListener { onOperatorClicked("÷") }

        findViewById<Button>(R.id.button_plus).setOnClickListener {
            calculator.calculate()
            updateDisplay()
        }
        findViewById<Button>(R.id.button_c).setOnClickListener {
            calculator.calculate()
            updateDisplay()
        }
        updateDisplay()
    }

    private fun updateDisplay() {
        displayText.text = calculator.display
    }

    private fun onOperatorClicked(op: String) {
        calculator.inputOperator(op)
        updateDisplay()

    }
}

