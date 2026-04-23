package com.example.massagetime.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.util.*

@Composable
fun NewBookingScreen(
    navController: NavController,
    onSave: (Booking, String, String) -> Unit
) {

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var date by remember { mutableStateOf("Select date") }
    var time by remember { mutableStateOf("Select time") }

    var type by remember { mutableStateOf("Select type") }
    var duration by remember { mutableStateOf("Select duration") }

    val datePicker = DatePickerDialog(
        context,
        { _, year, month, day ->
            date = "$day/${month + 1}/$year"
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    val timePicker = TimePickerDialog(
        context,
        { _, hour, minute ->
            time = String.format("%02d:%02d", hour, minute)
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        true
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F0F0))
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            IconButton(onClick = {
                navController.popBackStack()
            }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxSize()
        ) {

            Text(
                text = "New Booking",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            SectionTitle("Client")

            CardBox {
                InputField(name, "Client name") { name = it }
                Divider()
                InputField(phone, "Phone number") { phone = it }
                Divider()
                InputField(email, "Email address") { email = it }
            }

            Spacer(modifier = Modifier.height(16.dp))

            SectionTitle("Date")
            ClickableBox(date) { datePicker.show() }

            Spacer(modifier = Modifier.height(12.dp))

            SectionTitle("Time")
            ClickableBox(time) { timePicker.show() }

            Spacer(modifier = Modifier.height(12.dp))

            SectionTitle("Type of massage")
            DropdownField(
                selected = type,
                options = listOf("Classic", "Relax", "Sports"),
                onSelected = { type = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            SectionTitle("Duration")
            DropdownField(
                selected = duration,
                options = listOf("30 min", "45 min", "60 min", "90 min"),
                onSelected = { duration = it }
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {

                    if (name.isBlank()) {
                        Toast.makeText(context, "Enter client name", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    if (date == "Select date") {
                        Toast.makeText(context, "Select date", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    if (time == "Select time") {
                        Toast.makeText(context, "Select time", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    val booking = Booking(
                        date = date,
                        time = time,
                        clientName = name,
                        service = "$type $duration"
                    )

                    onSave(booking, phone, email)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save booking")
            }
        }
    }
}

// 🔽🔽🔽 TO BYŁO BRAKUJĄCE 🔽🔽🔽

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = Color.Gray,
        modifier = Modifier.padding(bottom = 6.dp)
    )
}

@Composable
fun CardBox(content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            content()
        }
    }
}

@Composable
fun InputField(value: String, placeholder: String, onChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onChange,
        placeholder = { Text(placeholder) },
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent
        )
    )
}

@Composable
fun ClickableBox(text: String, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(16.dp),
            color = if (text.contains("Select")) Color.Gray else Color.Black
        )
    }
}

@Composable
fun DropdownField(
    selected: String,
    options: List<String>,
    onSelected: (String) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    Box {

        Card(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
        ) {
            Text(
                text = selected,
                modifier = Modifier.padding(16.dp),
                color = if (selected.contains("Select")) Color.Gray else Color.Black
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}