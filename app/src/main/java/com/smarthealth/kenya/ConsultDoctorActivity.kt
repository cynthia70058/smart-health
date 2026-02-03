package com.smarthealth.kenya

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DoctorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consult_doctor)

        val btnDrJohn = findViewById<Button>(R.id.btnDrJohn)
        val btnDrGrace = findViewById<Button>(R.id.btnDrGrace)
        val btnDrAli = findViewById<Button>(R.id.btnDrAli)

        val btnChatDrJohn = findViewById<Button>(R.id.btnChatDrJohn)
        val btnChatDrGrace = findViewById<Button>(R.id.btnChatDrGrace)
        val btnChatDrAli = findViewById<Button>(R.id.btnChatDrAli)

        btnDrJohn.setOnClickListener {
            contactDoctor("John Mwangi", "0712345678")
        }

        btnDrGrace.setOnClickListener {
            contactDoctor("Grace Achieng", "0723456789")
        }

        btnDrAli.setOnClickListener {
            contactDoctor("Ali Hussein", "0734567890")
        }
        //chat on Whatsapp
        btnChatDrJohn.setOnClickListener {
            chatOnWhatsapp("Drz JOhn","254712345678")
        }
        btnChatDrGrace.setOnClickListener {
            chatOnWhatsapp( "Dr Grace", "254723456789")
        }
        btnChatDrAli.setOnClickListener {
            chatOnWhatsapp("John Mwangi", "254734567890")
        }

    }

    private fun contactDoctor(name: String, number: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:$number")
        startActivity(intent)
    }
    private fun chatOnWhatsapp(name: String, number: String) {
        val chatIntent = Intent(Intent.ACTION_VIEW)
        chatIntent.data = Uri.parse("https://wa.me/254712345678")
        startActivity(intent)
    }
}