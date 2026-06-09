package com.example.sokoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.loopj.android.http.RequestParams

class SigninActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systemBar = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBar.left,systemBar.top ,systemBar.right,systemBar.bottom)
            insets
        }
        val email = findViewById<TextInputEditText>(R.id.email)
        val password = findViewById<TextInputEditText>(R.id.password)
        val signinBtn = findViewById<Button>(R.id.signin)

        signinBtn.setOnClickListener{
            val api = "https://liliana.alwaysdata.net/api/signin"
            //create object for user before
            val data = RequestParams()
            data.put("email",email.text.toString().trim())
            data.put("password",password.text.toString().trim())
            //create object of class api helper to allow access to api
            val helper = ApiHelper(applicationContext)
            //post the data to the api
            helper.post(api, data)


        }

    }
}