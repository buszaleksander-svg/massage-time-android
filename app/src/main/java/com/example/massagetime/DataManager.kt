package com.example.massagetime

import android.content.Context
import com.example.massagetime.ui.screens.Booking
import com.example.massagetime.ui.screens.Client
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object DataManager {

    private const val PREFS_NAME = "massage_prefs"
    private const val BOOKINGS_KEY = "bookings"
    private const val CLIENTS_KEY = "clients"

    private val gson = Gson()

    // 🔥 SAVE BOOKINGS
    fun saveBookings(context: Context, bookings: List<Booking>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = gson.toJson(bookings)
        prefs.edit().putString(BOOKINGS_KEY, json).apply()
    }

    // 🔥 LOAD BOOKINGS
    fun loadBookings(context: Context): List<Booking> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(BOOKINGS_KEY, null) ?: return emptyList()

        val type = object : TypeToken<List<Booking>>() {}.type
        return gson.fromJson(json, type)
    }

    // 🔥 SAVE CLIENTS
    fun saveClients(context: Context, clients: List<Client>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = gson.toJson(clients)
        prefs.edit().putString(CLIENTS_KEY, json).apply()
    }

    // 🔥 LOAD CLIENTS
    fun loadClients(context: Context): List<Client> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(CLIENTS_KEY, null) ?: return emptyList()

        val type = object : TypeToken<List<Client>>() {}.type
        return gson.fromJson(json, type)
    }
}