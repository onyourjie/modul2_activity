package com.example.modulactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.modulactivity.ui.theme.ModulActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ModulActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // testing

                    // layout pertama menampilkan TextView “Hello World, nama_mahasiswa”
                    //LayoutPertama(modifier = Modifier.padding(innerPadding))

                    // untuk layout kedua menampilkan TextView “Nama - NIM mahasiswa”
                    //LayoutKedua(modifier = Modifier.padding(innerPadding))

                    // untuk layout ketiga Buat layout baru dengan isi dua buah EditText dengan ketentuan EditText pertama untuk
                    //firstname dan EditText kedua untuk lastname lalu tampilkan isi dari kedua edit text
                    //tersebut kedalam sebuah TextView , dan terapkan penggunaan save and restore instance
                    //state ketika orientasi perangkat berubah. dengan EditText dan Instance State
                    LayoutKetigaWithInstanceState(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// tugas nomer 1 layout pertama menggunakan TextView
@Composable
fun LayoutPertama(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hello World, [Nama Mahasiswa]",
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Normal
        )
    }
}

// layout kedua menggunakan TextView
@Composable
fun LayoutKedua(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "[Nama Mahasiswa] - [NIM Mahasiswa]",
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Normal
        )
    }
}

// tugas 3 layout ketiga menggunakan instance state
@Composable
fun LayoutKetigaWithInstanceState(modifier: Modifier = Modifier) {
    // menggunakan rememberSaveable untuk menyimpan state saat rotasi
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var fullName by rememberSaveable { mutableStateOf("Full Name akan ditampilkan disini") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = firstName,
            onValueChange = { firstName = it },
            label = { Text("First Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text("Last Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        Button(
            onClick = {
                fullName = if (firstName.isNotEmpty() && lastName.isNotEmpty()) {
                    "$firstName $lastName"
                } else {
                    "Mohon isi kedua nama!"
                }
            },
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            Text("Combine Names")
        }

        Text(
            text = fullName,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}