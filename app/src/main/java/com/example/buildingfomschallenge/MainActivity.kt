package com.example.buildingfomschallenge

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var firstName: EditText
    private lateinit var lastName: EditText
    private lateinit var email: EditText
    private lateinit var phoneNumber: EditText
    private lateinit var occupation: Spinner
    private lateinit var password: EditText
    private lateinit var registrationButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findById()

        registrationButton.setOnClickListener {
            onTheClick()
        }
    }

    private fun findById() {
        firstName = findViewById(R.id.edit_text_first_name)
        lastName = findViewById(R.id.edit_text_last_name)
        email = findViewById(R.id.edit_text_email)
        phoneNumber = findViewById(R.id.edit_text_phone_number)
        occupation = findViewById(R.id.spinner_occupation)
        password = findViewById(R.id.edit_text_password)
        registrationButton = findViewById(R.id.button_register)

        val spinnerValues: Array<String> = arrayOf(
            "Teacher",
            "Artist",
            "Engineer",
            "Nurse",
            "Doctor",
            "Musician",
            "Accountant",
            "Mechanic",
            "Lawyer"
        )

        val spinnerAdapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, spinnerValues)
        occupation.adapter = spinnerAdapter
    }

    private fun onTheClick() {
        val user_info = UserInfo(
            firstName.text.toString(),
            lastName.text.toString(),
            email.text.toString(),
            phoneNumber.text.toString(),
            occupation.selectedItem.toString(),
            password.text.toString()
        )

        val previewActivityIntent = Intent(this, PreviewActivity::class.java)
        previewActivityIntent.putExtra("User Info", user_info)
        startActivity(previewActivityIntent)
    }
}