package com.example.massagetime.navigation

import android.widget.Toast
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.*
import com.example.massagetime.DataManager
import com.example.massagetime.ui.screens.*

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val context = LocalContext.current

    val bookings = remember {
        mutableStateListOf<Booking>().apply {
            addAll(DataManager.loadBookings(context))
        }
    }

    val clients = remember {
        mutableStateListOf<Client>().apply {
            addAll(DataManager.loadClients(context))
        }
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        // HOME
        composable("home") {
            HomeScreen(
                navController = navController,
                bookings = bookings,
                onDelete = { booking ->
                    bookings.remove(booking)
                    DataManager.saveBookings(context, bookings)
                }
            )
        }

        // NEW BOOKING
        composable("new_booking") {
            NewBookingScreen(
                navController = navController,
                onSave = { booking, phone, email ->

                    bookings.add(booking)
                    DataManager.saveBookings(context, bookings)

                    val existingClient = clients.find { it.name == booking.clientName }

                    if (existingClient == null) {
                        val newClient = Client(
                            name = booking.clientName,
                            phone = phone,
                            email = email,
                            notes = ""
                        )
                        clients.add(newClient)
                    } else {
                        val index = clients.indexOf(existingClient)

                        clients[index] = existingClient.copy(
                            phone = if (phone.isNotEmpty()) phone else existingClient.phone,
                            email = if (email.isNotEmpty()) email else existingClient.email
                        )
                    }

                    DataManager.saveClients(context, clients)

                    Toast.makeText(context, "Booking saved", Toast.LENGTH_SHORT).show()

                    navController.popBackStack()
                }
            )
        }

        // CLIENTS
        composable("clients") {
            MyClientsScreen(
                navController = navController,
                clients = clients
            )
        }

        // CLIENT PROFILE
        composable("client_profile/{name}") { backStackEntry ->

            val name = backStackEntry.arguments?.getString("name")
            val client = clients.find { it.name == name }

            if (client != null) {
                ClientProfileScreen(
                    navController = navController,
                    client = client,
                    bookings = bookings
                )
            }
        }
    }
}