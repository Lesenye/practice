package com.example.practice

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice.ui.theme.PracticeTheme

class KendrickLamar : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ElevatedButton(
                        onClick = {}
                    ) {
                        Text("SHUFFLE")
                    }
                    ////list
                    LazyColumn {
                        items(1){ index ->
                            Text(text = "Whatever it is")
                            Text(text = "Ear destroyers")
                            Text(text = "Ass")
                            Text(text = "Yeah NO")
                            Text(text = "Sample")
                        }

                    }
                    Row(){
                        ElevatedButton(
                            onClick = {
                                val intent = Intent(this@KendrickLamar, Suggestion::class.java)
                                startActivity(intent)
                            }
                        ) {
                            Text("BACK")
                        }

                        ElevatedButton(
                            onClick = {
                                finishAffinity()
                            }
                        ) {
                            Text("Exit")
                        }
                    }

                }
            }
        }
    }
}