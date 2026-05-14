package com.example.raitavarta

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class DailyTipsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_daily_tips)

        val backBtn =
            findViewById<ImageView>(R.id.backBtn)

        val viewPager =
            findViewById<ViewPager2>(R.id.viewPagerTips)

        backBtn.setOnClickListener {

            finish()
        }

        val tips = listOf(

            TipModel(
                "🌽 ಫಾಲ್ ಆರ್ಮಿವರ್ಮ್ ಕೀಟ",
                "ಮೆಕ್ಕೆಜೋಳದಲ್ಲಿ ಫಾಲ್ ಆರ್ಮಿವರ್ಮ್ ಕಂಡುಬಂದರೆ Emamectin Benzoate 5SG ಔಷಧಿಯನ್ನು ಸಿಂಪಡಿಸಿ.",
                R.drawable.maize_pest
            ),

            TipModel(
                "🍅 ಹಣ್ಣು ಈಗೆ ನಿಯಂತ್ರಣ",
                "ತರಕಾರಿ ಬೆಳೆಗಳಲ್ಲಿ ಹಣ್ಣು ಈಗೆ ನಿಯಂತ್ರಣಕ್ಕೆ Pheromone Trap ಬಳಸುವುದು ಉತ್ತಮ ವಿಧಾನವಾಗಿದೆ.",
                R.drawable.fruitfly
            ),

            TipModel(
                "🌾 ಶೀತ್ ಬ್ಲೈಟ್ ರೋಗ",
                "ಭತ್ತದಲ್ಲಿ ಶೀತ್ ಬ್ಲೈಟ್ ರೋಗ ಕಂಡುಬಂದರೆ ತಕ್ಷಣ ಶಿಲೀಂಧ್ರನಾಶಕ ಬಳಸಿ ಬೆಳೆ ರಕ್ಷಿಸಿ.",
                R.drawable.paddy_disease
            ),

            TipModel(
                "🟨 ಸ್ಟಿಕ್ಕಿ ಟ್ರ್ಯಾಪ್ ಬಳಕೆ",
                "Yellow Sticky Trap ಬಳಸುವುದರಿಂದ ಸಣ್ಣ ಕೀಟಗಳನ್ನು ಸುಲಭವಾಗಿ ನಿಯಂತ್ರಿಸಬಹುದು.",
                R.drawable.stickytrap
            )
        )

        val adapter = TipAdapter(tips)

        viewPager.adapter = adapter
    }
}