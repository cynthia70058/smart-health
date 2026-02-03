package com.smarthealth.kenya

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OrderMedicineActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_medicine)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etSymptoms = findViewById<EditText>(R.id.etSymptoms)
        val etMedicine = findViewById<EditText>(R.id.etMedicine)
        val etPrescriptionRef = findViewById<EditText>(R.id.etPrescriptionRef)
        val btnSubmitOrder = findViewById<Button>(R.id.btnSubmitOrder)

        btnSubmitOrder.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val symptoms = etSymptoms.text.toString().trim()
            val medicine = etMedicine.text.toString().trim()
            val prescriptionRef = etPrescriptionRef.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty() || symptoms.isEmpty() || medicine.isEmpty()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT)
                    .show()
            } else {
                val summary = """
                    ✅ Order Submitted Successfully!

                    👤 Name: $name
                    📞 Phone: $phone

                    🤒 Symptoms: $symptoms
                    💊 Requested Medicine: $medicine
                    🧾 Prescription Reference: ${if (prescriptionRef.isEmpty()) "Not provided" else prescriptionRef}
                """.trimIndent()

                Toast.makeText(this, summary, Toast.LENGTH_LONG).show()
            }
        }
    }
}