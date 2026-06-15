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
    var namaSiswa by remember { mutableStateOf("")}
    var nilaiHarian by remember { mutableStateOf("")}
    var nilaiUTS by remember { mutableStateOf("")}
    var nilaiUAS by remember { mutableStateOf("")}

    var nilaiAkhir by remember { mutableStateOf("")}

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
            value = namaSiswa,
            onValueChange = { namaSiswa = it },
            label = { Text("Nama Siswa") }
        )
        TextField(
            value = nilaiHarian,
            onValueChange = { nilaiHarian = it },
            label = { Text("Nilai Harian") }
        )
        TextField(
            value = nilaiUTS,
            onValueChange = { nilaiUTS = it },
            label = { Text("Nilai UTS") }
        )
        TextField(
            value = nilaiUAS,
            onValueChange = { nilaiUAS = it },
            label = { Text("Nilai UAS") }
        )

        Button(
            onClick = {
                val nHarianInt = nilaiHarian.toIntOrNull() ?: 0
                val nUTSInt = nilaiUTS.toIntOrNull() ?: 0
                val nUASInt = nilaiUAS.toIntOrNull() ?: 0

                val nilaiRataRata = (nHarianInt + nUTSInt + nUASInt) / 3

                nilaiAkhir = if (nilaiRataRata in 90..100){
                    "A"
                } else if (nilaiRataRata in 80..89) {
                    "B (Baik)"
                } else if (nilaiRataRata in 70..79) {
                    "C (Cukup)"
                } else if (nilaiRataRata in 60..69) {
                    "D (Kurang)"
                } else {
                    "E (Tidak Lulus)"
                }
            }
        ) {
            Text("Simpan dan Hitung")
        }

        if (nilaiAkhir.isNotEmpty()){
            Text(
                text = "$namaSiswa, Kamu mendapatkan Grade $nilaiAkhir"
            )
        }
    }
}