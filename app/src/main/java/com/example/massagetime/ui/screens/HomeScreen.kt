package com.example.massagetime.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.*

// 🔥 DATA CLASS
data class Booking(
    val date: String,
    val time: String,
    val clientName: String,
    val service: String
)

// 🔥 HOME SCREEN
@Composable
fun HomeScreen(
    navController: NavController,
    bookings: MutableList<Booking>,
    onDelete: (Booking) -> Unit
) {

    // 🔥 DZISIEJSZA DATA
    val today = remember {
        val date = Date()
        val format = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault())
        "Today – " + format.format(date)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {

        // 🔥 HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {
                Text(
                    "MassageTime",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = today,
                    color = Color(0xFF1976D2),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Button(onClick = {
                navController.navigate("clients")
            }) {
                Text("My Clients")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔥 LISTA
        LazyColumn {
            items(bookings) { booking ->
                BookingItem(
                    booking = booking,
                    onDelete = { onDelete(booking) },
                    onClick = {
                        navController.navigate("client_profile/${booking.clientName}")
                    }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navController.navigate("new_booking")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("New Booking")
        }
    }
}

// 🔥 ITEM + CONFIRM DIALOG
@Composable
fun BookingItem(
    booking: Booking,
    onDelete: () -> Unit,
    onClick: () -> Unit
) {

    var showDialog by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {
                Text("${booking.date} ${booking.time} ${booking.clientName}")
                Text(booking.service, color = Color.Gray)
            }

            Text(
                text = "Remove",
                color = Color.Red,
                modifier = Modifier.clickable {
                    showDialog = true
                }
            )
        }
    }

    // 🔥 DIALOG
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    onDelete()
                    showDialog = false
                }) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDialog = false
                }) {
                    Text("Cancel")
                }
            },
            title = { Text("Delete booking") },
            text = { Text("Are you sure?") }
        )
    }
}