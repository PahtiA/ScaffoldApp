package com.example.scaffoldapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.scaffoldapp.ui.screens.ScaffoldApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScaffoldApp() // ei ole themes ku oli hirvee säätö sen kanssa ku ui mulla sekoili alussa nii päädyin poistaan theme kt sun muut härpelit kun ne ei tässä tehtävässä ollut olennaisia
        }
    }
}
