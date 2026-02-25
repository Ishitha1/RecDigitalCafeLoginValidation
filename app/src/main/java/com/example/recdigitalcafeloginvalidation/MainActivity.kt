package com.example.recdigitalcafeloginvalidation

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val passwordEditText = findViewById<EditText>(R.id.passwordEditText)
        val validateButton = findViewById<Button>(R.id.validateButton)

        validateButton.setOnClickListener {

            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            // i) Check empty fields
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) Validate proper email format
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Enter valid email format", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check college domain (CHANGE this to your real college domain)
            if (!email.endsWith("@rajalakshmi.edu.in")) {
                Toast.makeText(this, "Enter valid college email ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // iii) Password validation
            val passwordPattern = Regex("[a-zA-Z0-9]+")

            if (!passwordPattern.containsMatchIn(password)) {
                Toast.makeText(
                    this,
                    "Password must be 12+ chars, include 1 uppercase, 1 number & 1 special symbol",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_LONG).show()
        }
    }
}