package com.example.movieapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBasic = findViewById<Button>(R.id.btnBasic)
        val btnAdditional = findViewById<Button>(R.id.btnAdditional)

        val basicLayout = findViewById<LinearLayout>(R.id.basicLayout)
        val additionalLayout = findViewById<LinearLayout>(R.id.additionalLayout)

        btnBasic.setOnClickListener {
            basicLayout.visibility = View.VISIBLE
            additionalLayout.visibility = View.GONE
        }

        btnAdditional.setOnClickListener {
            basicLayout.visibility = View.GONE
            additionalLayout.visibility = View.VISIBLE
        }
    }
}