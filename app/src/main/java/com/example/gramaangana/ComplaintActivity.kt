package com.example.gramaangana

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class ComplaintActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_complaint)

        val titleEditText = findViewById<EditText>(R.id.titleEditText)
        val descriptionEditText = findViewById<EditText>(R.id.descriptionEditText)
        val uploadButton = findViewById<Button>(R.id.uploadButton)

        uploadButton.setOnClickListener {

            val title = titleEditText.text.toString()
            val description = descriptionEditText.text.toString()

            val database = FirebaseDatabase.getInstance()
            val ref = database.getReference("Complaints")

            val complaintId = ref.push().key

            val complaintData = mapOf(
                "title" to title,
                "description" to description
            )

            if (complaintId != null) {
                ref.child(complaintId).setValue(complaintData)
                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Complaint Uploaded Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                        titleEditText.text.clear()
                        descriptionEditText.text.clear()
                    }
            }
        }
    }
}