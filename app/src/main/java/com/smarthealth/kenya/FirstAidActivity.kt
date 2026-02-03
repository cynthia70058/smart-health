package com.smarthealth.kenya

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog

class FirstAidActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_first_aid)


        //Link buttons from XML
        val btnBleeding: Button = findViewById<Button>(R.id.btnBleeding)
        val btnFainting: Button = findViewById<Button>(R.id.btnFainting)
        val btnBurns: Button = findViewById<Button>(R.id.btnBurns)
        //Show offline first aid info
        btnBleeding.setOnClickListener {
            showGuide(
                "How to stop Bleeding",
                """
            1:Apply firm pressure with a clean cloth
            2:Do not remove the cloth if blood soaks through-add another.
            3:keep pressing until bleeding slows.
            4:Raise the injured area above hearts level
            4:Seeks medical help.
            """
                    .trimIndent()
            )
        }
        btnFainting.setOnClickListener {
            showGuide(
                "What to do when someone faints",
                """
                1:lay the person flat on their back
                2:Loosen tight clothing
                3:Raise their legs slightly.
                4:Keep air moving and let them rest
                5:seek medical help if they do not wake within a minute.
                """
                    .trimIndent()
            )
        }
        btnBurns.setOnClickListener {
            showGuide(
                "Treating Burns",
                """
                1.cool the burn with clean running water for 10-20 minutes.
                2.Do not apply oil,butter,or toothpaste.
                3.Cover loosely with a clean,dry cloth
                4: Get medical help if blistering or deep burn occurs
                """
                    .trimIndent()
            )


        }
    }
    private fun showGuide(title: String,message: String){
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK",null)
            .show()
        }
    }
