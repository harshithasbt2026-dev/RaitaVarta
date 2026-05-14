package com.example.raitavarta

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val dailyTipsBtn = findViewById<Button>(R.id.btnDailyTips)

        dailyTipsBtn.setOnClickListener {
            val intent = Intent(this, DailyTipsActivity::class.java)
            startActivity(intent)
        }
        val cropsBtn = findViewById<Button>(R.id.btnCrops)

        cropsBtn.setOnClickListener {
            val intent = Intent(this, CropsActivity::class.java)
            startActivity(intent)
        }
        val expertBtn = findViewById<Button>(R.id.btnExpert)

        expertBtn.setOnClickListener {
            startActivity(Intent(this, AskExpertActivity::class.java))
        }
        val successBtn = findViewById<Button>(R.id.btnSuccess)

        successBtn.setOnClickListener {
            startActivity(Intent(this, SuccessStoryActivity::class.java))
        }
    }
}