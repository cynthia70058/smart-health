package com.smarthealth.kenya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Declare buttons for all features
    private lateinit var btnFirstAid: Button
    private lateinit var btnConsultDoctor: Button
    private lateinit var btnEmergency: Button
    private lateinit var btnMedicine: Button
    private lateinit var btnNearbyHospitals: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Link each button with its ID from activity_main.xml
        btnFirstAid = findViewById(R.id.btnFirstAid)
        btnConsultDoctor = findViewById(R.id.btnConsultDoctor)
        btnEmergency = findViewById(R.id.btnEmergency)
        btnMedicine = findViewById(R.id.btnOrderMedicine)
        btnNearbyHospitals = findViewById(R.id.btnNearbyHospitals) // renamed to Nearby Hospitals

        // 🔹 Go to First Aid (offline help)
        btnFirstAid.setOnClickListener {
            val intent = Intent(this, FirstAidActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Go to Consult Doctor
        btnConsultDoctor.setOnClickListener {
            val intent = Intent(this, DoctorActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Go to Emergency Screen
        btnEmergency.setOnClickListener {
            val intent = Intent(this, EmergencyActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Go to Order Medicine Form
        btnMedicine.setOnClickListener {
            val intent = Intent(this,OrderMedicineActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Go to Nearby Hospitals (Google Maps)
        btnNearbyHospitals.text = "🏥 Nearby Hospitals"
        btnNearbyHospitals.setOnClickListener {
            val intent = Intent(this, LoadingMapActivity::class.java)
            startActivity(intent)
        }
    }
}