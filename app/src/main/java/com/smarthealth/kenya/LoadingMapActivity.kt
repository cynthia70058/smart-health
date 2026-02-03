package com.smarthealth.kenya

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class LoadingMapActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loading_map)

        // Delay 2 seconds then open Google Maps
        Handler(Looper.getMainLooper()).postDelayed({
            val gmmIntentUri = Uri.parse("geo:0,0?q=hospitals near me")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            startActivity(mapIntent)
            finish()
        }, 2000)
    }
}