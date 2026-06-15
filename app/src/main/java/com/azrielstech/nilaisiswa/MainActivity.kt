package com.azrielstech.nilaisiswa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.azrielstech.nilaisiswa.ui.theme.NilaiSiswaTheme
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NilaiSiswaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting( modifier: Modifier = Modifier) {
    var grade by remember {
        mutableStateOf("")
    }
    var gradeInt = grade.toIntOrNull() ?: 0

    var nama by remember {
        mutableStateOf("")
    }
    var Tugas by remember {
        mutableStateOf("")
    }
    val tugasAsInt = Tugas.toIntOrNull() ?: 0
    var UTS by remember {
        mutableStateOf("")
    }
    val UTSAsInt = UTS.toIntOrNull() ?: 0
    var UAS by remember {
        mutableStateOf("")
    }
    val UASAsInt = UAS.toIntOrNull() ?: 0

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Aplikasi Nilai Siswa",
            style = TextStyle(
                    color = Color.Red,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            fontFamily = FontFamily.SansSerif
            )
        )

        TextField(
            value = nama,
            onValueChange = {
                nama = it
            },
            label = {
                Text("Nama Siswa")
            }
        )
        TextField(
            value = tugasAsInt,
            onValueChange = {
                tugasAsInt = it
            },
            label = {
                Text("Nama Tugas")
            }
        )
        TextField(
            value = UTS,
            onValueChange = {
                UTS = it
            },
            label = {
                Text("Nilai UTS")
            }
        )
        TextField(
            value = UAS,
            onValueChange = {
                UAS = it
            },
            label = {
                Text("Nilai UAS")
            }
        )

        Button(
            onClick = {

            }
        ) {
            Text("Simpan")
        }
    }
}