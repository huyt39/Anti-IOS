package com.example.mycalculator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class CalculatorActivity : AppCompatActivity() {
    
    private lateinit var displayText: TextView
    private var currentNumber: String = "0"
    private var previousNumber: String = ""
    private var operation: String = ""
    private var shouldResetDisplay: Boolean = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)
        
        displayText = findViewById(R.id.display_text)
        
        // Số và dấu chấm
        findViewById<Button>(R.id.btn_0).setOnClickListener { appendNumber("0") }
        findViewById<Button>(R.id.btn_1).setOnClickListener { appendNumber("1") }
        findViewById<Button>(R.id.btn_2).setOnClickListener { appendNumber("2") }
        findViewById<Button>(R.id.btn_3).setOnClickListener { appendNumber("3") }
        findViewById<Button>(R.id.btn_4).setOnClickListener { appendNumber("4") }
        findViewById<Button>(R.id.btn_5).setOnClickListener { appendNumber("5") }
        findViewById<Button>(R.id.btn_6).setOnClickListener { appendNumber("6") }
        findViewById<Button>(R.id.btn_7).setOnClickListener { appendNumber("7") }
        findViewById<Button>(R.id.btn_8).setOnClickListener { appendNumber("8") }
        findViewById<Button>(R.id.btn_9).setOnClickListener { appendNumber("9") }
        // Nút dấu chấm không dùng vì chỉ tính số nguyên
        
        // Phép toán
        findViewById<Button>(R.id.btn_add).setOnClickListener { setOperation("+") }
        findViewById<Button>(R.id.btn_sub).setOnClickListener { setOperation("-") }
        findViewById<Button>(R.id.btn_mul).setOnClickListener { setOperation("x") }
        findViewById<Button>(R.id.btn_div).setOnClickListener { setOperation("/") }
        findViewById<Button>(R.id.btn_eq).setOnClickListener { calculate() }
        
        // Đổi dấu
        findViewById<Button>(R.id.btn_sign).setOnClickListener { toggleSign() }
        
        // Các nút xóa
        findViewById<Button>(R.id.btn_bs).setOnClickListener { backspace() }
        findViewById<Button>(R.id.btn_ce).setOnClickListener { clearEntry() }
        findViewById<Button>(R.id.btn_c).setOnClickListener { clear() }
    }
    
    private fun appendNumber(digit: String) {
        if (shouldResetDisplay) {
            currentNumber = "0"
            shouldResetDisplay = false
        }
        
        if (currentNumber == "0" || currentNumber == "Error") {
            currentNumber = digit
        } else {
            currentNumber += digit
        }
        
        updateDisplay()
    }
    
    private fun setOperation(op: String) {
        if (previousNumber.isNotEmpty() && currentNumber.isNotEmpty() && !shouldResetDisplay) {
            calculate()
        }
        
        previousNumber = currentNumber
        operation = op
        shouldResetDisplay = true
    }
    
    private fun calculate() {
        if (previousNumber.isEmpty() || operation.isEmpty()) {
            return
        }
        
        val prev = previousNumber.toIntOrNull()
        val curr = currentNumber.toIntOrNull()
        
        if (prev == null || curr == null) {
            return
        }
        
        val result = when (operation) {
            "+" -> prev + curr
            "-" -> prev - curr
            "x" -> prev * curr
            "/" -> {
                if (curr != 0) {
                    prev / curr  // Chia số nguyên, kết quả sẽ là số nguyên
                } else {
                    // Chia cho 0 - hiển thị lỗi
                    currentNumber = "Error"
                    previousNumber = ""
                    operation = ""
                    shouldResetDisplay = false
                    displayText.text = "Error"
                    return
                }
            }
            else -> curr
        }
        
        currentNumber = result.toString()
        previousNumber = ""
        operation = ""
        shouldResetDisplay = true
        updateDisplay()
    }
    
    private fun toggleSign() {
        if (currentNumber == "0") return
        
        val num = currentNumber.toIntOrNull()
        if (num != null) {
            currentNumber = (-num).toString()
            updateDisplay()
        }
    }
    
    private fun backspace() {
        if (shouldResetDisplay) {
            currentNumber = "0"
            shouldResetDisplay = false
            updateDisplay()
            return
        }
        
        if (currentNumber.length > 1) {
            currentNumber = currentNumber.dropLast(1)
        } else {
            currentNumber = "0"
        }
        updateDisplay()
    }
    
    private fun clearEntry() {
        currentNumber = "0"
        updateDisplay()
    }
    
    private fun clear() {
        currentNumber = "0"
        previousNumber = ""
        operation = ""
        shouldResetDisplay = false
        updateDisplay()
    }
    
    private fun updateDisplay() {
        if (currentNumber != "Error") {
            displayText.text = currentNumber
        }
    }
}

