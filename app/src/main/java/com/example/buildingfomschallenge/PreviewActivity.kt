package com.example.buildingfomschallenge

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.net.toUri

class PreviewActivity : AppCompatActivity() {

    private lateinit var textViewFirstName: TextView
    private lateinit var textViewLastName: TextView
    private lateinit var textViewEmail: TextView
    private lateinit var textViewPhoneNumber: TextView
    private lateinit var textViewOccupation: TextView
    private lateinit var userInfo: UserInfo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preview)

        textViewFirstName = findViewById(R.id.text_view_first_name)
        textViewLastName = findViewById(R.id.text_view_last_name)
        textViewEmail = findViewById(R.id.text_view_email)
        textViewPhoneNumber = findViewById(R.id.text_view_phone_number)
        textViewOccupation = findViewById(R.id.text_view_occupation)

        displayMessage()
        sendSMS()
        sendEmail()

    }

    private fun displayMessage() {
        userInfo = intent.getSerializableExtra("User Info") as UserInfo
        textViewFirstName.text = userInfo.firstName
        textViewLastName.text = userInfo.lastName
        textViewEmail.text = userInfo.email
        textViewPhoneNumber.text = userInfo.phoneNumber
        textViewOccupation.text = userInfo.occupation

    }

    private fun sendSMS(){
        textViewPhoneNumber.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = "smsto: ${userInfo.phoneNumber}".toUri()
            }
            startActivity(intent)
        }
    }

    private fun sendEmail(){
        textViewEmail.setOnClickListener {
            Log.d("AAAA","Clic")
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = "mailto: ${userInfo.email}".toUri() // Only email apps handle this.
            }
            startActivity(intent)

        }
    }
}