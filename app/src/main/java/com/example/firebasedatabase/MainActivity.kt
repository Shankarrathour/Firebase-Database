package com.example.firebasedatabase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {
    lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
       val etMail = findViewById<TextInputEditText>(R.id.etMail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etUnique  = findViewById<TextInputEditText>(R.id.etUnique)
        val btnSignup = findViewById<Button>(R.id.btnSignup)

        btnSignup.setOnClickListener {
            val name = etName.text.toString()
            val mail = etMail.text.toString()
            val Password = etPassword.text.toString()
            val UniqueID = etUnique.text.toString()

            val user = User(name,mail, Password, UniqueID)
            database = FirebaseDatabase.getInstance().getReference("Users")
            database.child(UniqueID).setValue(user).addOnSuccessListener {
                etName.text?.clear()
                etMail.text?.clear()
                etPassword.text?.clear()
                etUnique.text?.clear()

                Toast.makeText(this, "User Registred", Toast.LENGTH_SHORT).show()
            }.addOnFailureListener {
                Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
            }
        }
        val signIntext = findViewById<TextView>(R.id.tvSignIN)
        signIntext.setOnClickListener {
            val openSignInActivity = Intent(this, SignInActivity::class.java)
            startActivity(openSignInActivity)
        }

    }

}