package com.example.broadcastbestpractice

import android.content.Intent
import android.os.Bundle

import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class LoginActivity: BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        val login=findViewById<Button>(R.id.loginButton)
        val accountEdit=findViewById<TextView>(R.id.accountText)
        val passwordEdit=findViewById<TextView>(R.id.passwordText)
        login.setOnClickListener {
            val account=accountEdit.text.toString()
            val password=passwordEdit.text.toString()

            if (account=="admin"&&password=="admin"){
                val intent= Intent(this, SecondActivity::class.java)
                startActivity(intent)
                finish()
            }else{
                Toast.makeText(this,"Error account or password", Toast.LENGTH_SHORT).show()
            }

        }
    }
}