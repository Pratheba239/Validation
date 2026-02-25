package com.example.validationapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val username = findViewById<EditText>(R.id.etUsername)
        val id = findViewById<EditText>(R.id.etID)
        val button = findViewById<Button>(R.id.btnValidate)
        val result = findViewById<TextView>(R.id.tvResult)

        button.setOnClickListener {

            val nameInput = username.text.toString().trim()
            val idInput = id.text.toString().trim()

            // i) Both fields should not be empty
            if (nameInput.isEmpty() || idInput.isEmpty()) {
                result.text = "Both fields must not be empty"
                return@setOnClickListener
            }

            // ii) Name should contain only alphabets
            if (!nameInput.matches(Regex("^[a-zA-Z]+$"))) {
                result.text = "Username should contain alphabets only"
                return@setOnClickListener
            }

            // iii) ID should be numeric and exactly 4 digits
            if (!idInput.matches(Regex("^\\d{4}$"))) {
                result.text = "ID must be exactly 4 digits"
                return@setOnClickListener
            }

            result.text = "Validation Successful ✅"
        }
    }
}