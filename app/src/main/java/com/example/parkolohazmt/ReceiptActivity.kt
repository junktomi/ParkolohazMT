package com.example.parkolohazmt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class ReceiptActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val plate = intent.getStringExtra("plate") ?: ""
        val arrivalTime = intent.getLongExtra("arrival_time", 0)
        val departureTime = intent.getLongExtra("departure_time", 0)
        val minutes = intent.getLongExtra("minutes", 0)
        val fee = intent.getIntExtra("fee", 0)

        setContent {
            MaterialTheme {
                ReceiptScreen(
                    plate = plate,
                    arrivalTime = arrivalTime,
                    departureTime = departureTime,
                    minutes = minutes,
                    fee = fee,
                    onBack = { finish() }
                )
            }
        }
    }
}

@Composable
fun ReceiptScreen(
    plate: String,
    arrivalTime: Long,
    departureTime: Long,
    minutes: Long,
    fee: Int,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        Text("Fizetési bizonylat", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Rendszám: $plate", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Érkezés: ${formatDateTime(arrivalTime)}")
                Text("Távozás: ${formatDateTime(departureTime)}")
                Text("Parkolási idő: ${minutes / 60} óra ${minutes % 60} perc")
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                Text("Fizetendő összeg: $fee Ft", style = MaterialTheme.typography.titleLarge)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Vissza a parkolóhoz")
        }
    }
}
