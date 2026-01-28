package com.example.businesscard   // 🔥 PHẢI ĐÚNG PACKAGE

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BusinessCardTheme {

                // 👉 CHỈ ĐỔI BÀI Ở ĐÂY
                Bai5_Practice()

                // Bai2_Birthday()
                // Bai3_TextCombine()
                // Bai4_Image()
                // Bai5_Practice()
            }
        }
    }
}
