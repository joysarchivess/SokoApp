package com.example.sokoapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){v,insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left,systemBars.top,systemBars.right,systemBars.bottom)
            insets
        }
        //retrieve  the   product name & cost
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)
        //find name and cost view & replace
        val txtName : TextView = findViewById(R.id.txtProductName)
        val txtCost : TextView = findViewById(R.id.txtProductCost)
        txtName.text = name
        txtCost.text = "Ksh. $cost"

        //pay button
        val btnPay : Button = findViewById(R.id.pay)
        val edtPhone : TextInputEditText = findViewById(R.id.phone)
        btnPay.setOnClickListener {
            //set api end point
            val api = "http.//liliana.alwaysdata.net/api/mpesa_payment"
            val phone = edtPhone.text.toString().trim()
            //create data
            val data = RequestParams()
            data.put("amount",cost)
            data.put("phone",phone)
            //CREATE API END
            val helper = ApiHelper(applicationContext)
            helper.post(api,data)


        }




    }
}