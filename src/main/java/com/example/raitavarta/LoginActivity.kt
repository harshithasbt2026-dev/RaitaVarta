package com.example.raitavarta

import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class LoginActivity : AppCompatActivity() {

    private lateinit var etName: EditText

    // Voice Result Launcher

    private val speechLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == RESULT_OK) {

                val data = result.data

                val results =
                    data?.getStringArrayListExtra(
                        RecognizerIntent.EXTRA_RESULTS
                    )

                if (!results.isNullOrEmpty()) {

                    etName.setText(results[0])
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etName = findViewById(R.id.etName)

        val etMobile =
            findViewById<EditText>(R.id.etMobile)

        val spinnerDistrict =
            findViewById<Spinner>(R.id.spinnerDistrict)

        val btnContinue =
            findViewById<Button>(R.id.btnContinue)

        val btnVoice =
            findViewById<ImageButton>(R.id.btnVoice)

        // Karnataka Districts

        val districts = arrayOf(

            "ಬೆಂಗಳೂರು / Bengaluru",
            "ಮೈಸೂರು / Mysuru",
            "ಮಂಡ್ಯ / Mandya",
            "ಹಾಸನ / Hassan",
            "ಶಿವಮೊಗ್ಗ / Shivamogga",
            "ತುಮಕೂರು / Tumakuru",
            "ಉಡುಪಿ / Udupi",
            "ಧಾರವಾಡ / Dharwad",
            "ಬೆಳಗಾವಿ / Belagavi",
            "ಬಳ್ಳಾರಿ / Ballari"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            districts
        )

        spinnerDistrict.adapter = adapter

        // Voice Button

        btnVoice.setOnClickListener {

            try {

                val intent = Intent(
                    RecognizerIntent.ACTION_RECOGNIZE_SPEECH
                )

                intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                )

                intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE,
                    "kn-IN"
                )

                intent.putExtra(
                    RecognizerIntent.EXTRA_PROMPT,
                    "ರೈತರ ಹೆಸರು ಹೇಳಿ"
                )

                speechLauncher.launch(intent)

            } catch (e: Exception) {

                Toast.makeText(
                    this,
                    "Voice Input ಕೆಲಸ ಮಾಡುತ್ತಿಲ್ಲ",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Continue Button

        btnContinue.setOnClickListener {

            val name =
                etName.text.toString().trim()

            val mobile =
                etMobile.text.toString().trim()

            if (name.isEmpty()) {

                etName.error =
                    "ಹೆಸರು ನಮೂದಿಸಿ"

                return@setOnClickListener
            }

            if (mobile.length != 10) {

                etMobile.error =
                    "ಸರಿಯಾದ ಮೊಬೈಲ್ ಸಂಖ್ಯೆ ನಮೂದಿಸಿ"

                return@setOnClickListener
            }

            startActivity(
                Intent(this, HomeActivity::class.java)
            )

            finish()
        }
    }
}