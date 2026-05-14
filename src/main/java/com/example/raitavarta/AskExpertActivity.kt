package com.example.raitavarta

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AskExpertActivity : AppCompatActivity() {

    private val IMAGE_REQUEST_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ask_expert)

        val uploadBtn =
            findViewById<Button>(R.id.uploadBtn)

        val previewImage =
            findViewById<ImageView>(R.id.previewImage)

        val resultText =
            findViewById<TextView>(R.id.resultText)

        uploadBtn.setOnClickListener {

            val intent =
                Intent(Intent.ACTION_GET_CONTENT)

            intent.type = "image/*"

            startActivityForResult(
                intent,
                IMAGE_REQUEST_CODE
            )
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (
            requestCode == IMAGE_REQUEST_CODE &&
            resultCode == Activity.RESULT_OK &&
            data != null
        ) {

            val imageUri: Uri? = data.data

            val previewImage =
                findViewById<ImageView>(R.id.previewImage)

            val resultText =
                findViewById<TextView>(R.id.resultText)

            previewImage.setImageURI(imageUri)

            val diseaseResult = """

🌾 ರೋಗ:
ಗೋಧಿ ಕಂದು ಕಲೆ ರೋಗ

🌱 ಕಾರಣ:
ಈ ರೋಗವು ಶಿಲೀಂಧ್ರದಿಂದ ಉಂಟಾಗುತ್ತದೆ.

💊 ಸೂಕ್ತ ಔಷಧಿ:
Propiconazole 25 EC ಬಳಸಿ.

🚿 ಸಿಂಪಡಿಸುವ ವಿಧಾನ:
1 ಲೀಟರ್ ನೀರಿಗೆ 1 ಮಿಲಿ ಔಷಧಿ ಬೆರೆಸಿ ಸಿಂಪಡಿಸಿ.

⚠️ ತಡೆಯುವ ವಿಧಾನ:
• ಆರೋಗ್ಯಕರ ಬೀಜ ಬಳಸಿ
• ನೀರು ನಿಲ್ಲದಂತೆ ನೋಡಿಕೊಳ್ಳಿ
• ಸೋಂಕಿತ ಎಲೆಗಳನ್ನು ತೆಗೆದುಹಾಕಿ

✅ ರೈತರಿಗೆ ಸಲಹೆ:
ವಾರಕ್ಕೊಮ್ಮೆ ಬೆಳೆ ಪರಿಶೀಲಿಸಿ.

            """.trimIndent()

            resultText.text = diseaseResult
        }
    }
}