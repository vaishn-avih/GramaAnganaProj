package com.example.gramaangana

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val button = findViewById<Button>(R.id.openComplaintButton)

        button.setOnClickListener {

            val intent = Intent(this, ComplaintActivity::class.java)
            startActivity(intent)

        }
    }
}