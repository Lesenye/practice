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
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice.ui.theme.PracticeTheme

class Catalogue : ComponentActivity() {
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
                            Text(text = "Girls want girls")
                            Text(text = "Marvins Room")
                            Text(text = "Hope")
                            Text(text = "Shot of me")
                            Text(text = "Pimmies Dilema")
                        }

                    }
                    Row(){
                        ElevatedButton(
                            onClick = {
                                val intent = Intent(this@Catalogue, Suggestion::class.java)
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
