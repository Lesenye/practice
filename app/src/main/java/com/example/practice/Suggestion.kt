package com.example.practice

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice.ui.theme.PracticeTheme

class Suggestion : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                Column( modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ElevatedButton(
                        onClick = {
                            val intent = Intent(this@Suggestion, KabzaDeSmall::class.java)
                            startActivity(intent)
                        }
                    ) {
                        Text("Kabza De Small")
                    }
                    ElevatedButton(
                        onClick = {
                            val intent = Intent(this@Suggestion, Catalogue::class.java)
                            startActivity(intent)
                        }
                    ) {
                        Text("Drake")
                    }
                    ElevatedButton(
                        onClick = {
                            val intent = Intent(this@Suggestion, KendrickLamar::class.java)
                            startActivity(intent)

                        }
                    ) {
                        Text("Kendrick Lamar")
                    }

                    ElevatedButton(
                        onClick = {
                            val intent = Intent(this@Suggestion, MainActivity::class.java)
                            startActivity(intent)
                        }
                    ) {
                        Text("HOME")
                    }
                }
            }
        }
    }
}
