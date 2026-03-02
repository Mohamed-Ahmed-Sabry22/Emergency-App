package com.kabo.emergencyapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        AppCompatDelegate.setDefaultNightMode(
            AppCompatDelegate.MODE_NIGHT_NO
        )
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val emergencies = arrayListOf<Emergency>()
        emergencies.add(Emergency(R.drawable.policeman , "Police" , "122"))
        emergencies.add(Emergency(R.drawable.baby , "Child Rescue" , "16000"))
        emergencies.add(Emergency(R.drawable.firefighter,"Fire Truck" , "180"))
        emergencies.add(Emergency(R.drawable.ambulance, "Ambulance" , "123"))
        emergencies.add(Emergency(R.drawable.gas , "Gas Emergency" , "129"))

        val adapter = EmergencyAdapter(this , emergencies)
        val rv : RecyclerView = findViewById(R.id.rv)
        rv.adapter = adapter
    }
}