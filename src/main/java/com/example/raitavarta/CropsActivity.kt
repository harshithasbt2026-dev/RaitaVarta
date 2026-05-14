package com.example.raitavarta

import android.content.Intent
import android.widget.LinearLayout
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class CropsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crops)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val riceLayout = findViewById<LinearLayout>(R.id.riceCard)

        riceLayout.setOnClickListener {
            startActivity(Intent(this, RiceActivity::class.java))
        }

        // Ragi Card

        val ragiCard = findViewById<LinearLayout>(R.id.ragiCard)

        ragiCard.setOnClickListener {
            startActivity(Intent(this, RagiActivity::class.java))
        }
        val tomatoCard = findViewById<LinearLayout>(R.id.tomatoCard)

        tomatoCard.setOnClickListener {
            startActivity(Intent(this, TomatoActivity::class.java))
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}