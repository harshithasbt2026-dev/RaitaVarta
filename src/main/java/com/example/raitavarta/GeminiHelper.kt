package com.example.raitavarta

import android.graphics.Bitmap
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

object GeminiHelper {

    private val generativeModel = GenerativeModel(
        modelName = "gemini-pro-vision",
        apiKey = BuildConfig.GEMINI_API_KEY
    )

    suspend fun getCropAdvice(
        bitmap: Bitmap
    ): String {

        return try {

            val prompt = """
ಈ ಬೆಳೆ ಚಿತ್ರದ ಸಮಸ್ಯೆಯನ್ನು ಗುರುತಿಸಿ.

ಈ ಮಾದರಿಯಲ್ಲಿ ಉತ್ತರಿಸಿ:

🌱 ರೋಗ:
🌾 ಕಾರಣ:
💊 ಸೂಕ್ತ ಔಷಧಿ:
🚿 ಸಿಂಪಡಿಸುವ ವಿಧಾನ:
⚠️ ತಡೆಯುವ ವಿಧಾನ:
✅ ರೈತರಿಗೆ ಸಲಹೆ:

ಉತ್ತರವನ್ನು ಸರಳ ಕನ್ನಡದಲ್ಲಿ ನೀಡಿ.
""".trimIndent()

            val inputContent = content {

                image(bitmap)

                text(prompt)
            }

            val response =
                generativeModel.generateContent(
                    inputContent
                )

            response.text
                ?: "AI ಉತ್ತರ ಲಭ್ಯವಿಲ್ಲ"

        } catch (e: Exception) {

            "ದೋಷ: ${e.message}"
        }
    }
}