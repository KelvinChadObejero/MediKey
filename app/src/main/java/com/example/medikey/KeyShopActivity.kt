package com.example.medikey

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class KeyShopActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_key_shop)

        // BACK BUTTON

        val btnBack = findViewById<TextView>(R.id.btnBackShop)

        btnBack.setOnClickListener {
            finish()
        }

        // BUTTONS

        val btnBuyBiogesic =
            findViewById<Button>(R.id.btnBuyBiogesic)

        val btnBuyNeozep =
            findViewById<Button>(R.id.btnBuyNeozep)

        val btnBuyVitaminC =
            findViewById<Button>(R.id.btnBuyVitaminC)

        // BUY BIOGESIC

        btnBuyBiogesic.setOnClickListener {

            openCheckout(
                "Biogesic",
                "₱120"
            )
        }

        // BUY NEOZEP

        btnBuyNeozep.setOnClickListener {

            openCheckout(
                "Neozep",
                "₱180"
            )
        }

        // BUY VITAMIN C

        btnBuyVitaminC.setOnClickListener {

            openCheckout(
                "Vitamin C",
                "₱250"
            )
        }
    }

    private fun openCheckout(
        medicineName: String,
        medicinePrice: String
    ) {

        val intent =
            Intent(this, CheckoutPaymentActivity::class.java)

        intent.putExtra("medicine_name", medicineName)
        intent.putExtra("medicine_price", medicinePrice)

        startActivity(intent)
    }
}