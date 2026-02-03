package com.smarthealth.kenya

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class EmergencyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emergency)

        val btnAmbulance = findViewById<Button>(R.id.btnAmbulance)
        val btnPolice = findViewById<Button>(R.id.btnPolice)
        val btnFire = findViewById<Button>(R.id.btnFire)
        val btnRedCross = findViewById<Button>(R.id.btnRedCross)

        btnAmbulance.setOnClickListener {
            callNumber("999") // Ambulance
        }

        btnPolice.setOnClickListener {
            callNumber("112") // Police emergency line
        }

        btnFire.setOnClickListener {
            callNumber("0202344599") // Example Fire Brigade number
        }

        btnRedCross.setOnClickListener {
            callNumber("0700395395") // Kenya Red Cross number
        }
    }

    private fun callNumber(number: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:$number")
        startActivity(intent)
    }
}