package com.example.massagetime.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ClientProfileScreen(
    navController: NavController,
    client: Client,
    bookings: List<Booking>
) {

    // 🔥 filtrujemy wizyty tego klienta
    val clientBookings = bookings.filter {
        it.clientName == client.name
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F0F0))
    ) {

        // 🔝 TOP BAR
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Client profile",
                style = MaterialTheme.typography.titleLarge
            )
        }

        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {

            // 👤 DANE KLIENTA
            Card(
                shape = MaterialTheme.shapes.large,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = client.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = client.phone,
                        color = Color.Gray
                    )

                    Text(
                        text = client.email,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Client notes...",
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 📅 HISTORIA WIZYT
            Text(
                text = "Visit history",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                shape = MaterialTheme.shapes.large,
                modifier = Modifier.fillMaxWidth()
            ) {

                if (clientBookings.isEmpty()) {

                    Text(
                        text = "No visits yet",
                        modifier = Modifier.padding(16.dp),
                        color = Color.Gray
                    )

                } else {

                    Column(modifier = Modifier.padding(12.dp)) {

                        clientBookings.forEach { booking ->

                            Text(
                                text = "${booking.date} • ${booking.time} • ${booking.service}",
                                modifier = Modifier.padding(vertical = 6.dp)
                            )

                            Divider()
                        }
                    }
                }
            }
        }
    }
}