package com.example.firebasedatabase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
class SignInActivity : AppCompatActivity() {
    lateinit var databaseReference: DatabaseReference
    companion object{
        const val KEY1 = "com.example.firebasedatabase.SignInActivity.mail"
        const val KEY2 = "com.example.firebasedatabase.SignInActivity.name"
        const val KEY3 = "com.example.firebasedatabase.SignInActivity.id"


    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

        val SignInButton = findViewById<Button>(R.id.btnSignIn)
        val UserName = findViewById<TextInputEditText>(R.id.etUnique)

        SignInButton.setOnClickListener {
            val uniqueID = UserName.text.toString().trim()

            if (uniqueID.isNotEmpty()) {
                readData(uniqueID)
            } else {
                Toast.makeText(this, "Please enter user name", Toast.LENGTH_SHORT).show()
            }
        }
    } 
    private fun readData(uniqueID: String) {
        databaseReference = FirebaseDatabase.getInstance().getReference("Users")
        databaseReference.child(uniqueID).get().addOnSuccessListener {

            if(it.exists()){
                //welcome user in your app, with intent and also pass
                val email = it.child("mail").value
                val name = it.child("name").value
                val uniqueID = it.child("uniqueID").value

                val intentWelcome = Intent(this, WelcomeActivity::class.java)
                intentWelcome.putExtra(KEY1,email.toString())
                intentWelcome.putExtra(KEY2,name.toString())
                intentWelcome.putExtra(KEY3,uniqueID.toString())
                startActivity(intentWelcome)
            }else{
                Toast.makeText(this,"Failed", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this,"User does not exist, please first sign up", Toast.LENGTH_SHORT).show()
        }
    }
}



