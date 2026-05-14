package com.example.raitavarta

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class SuccessStoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_success_story)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {

        finish()

        return true
    }
}