package com.example.shoppinglist.data

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ShoppingItem(
    val id: Long = System.currentTimeMillis(),
    val name: String,
    val quantity: Int = 1,
    val isDone: Boolean = false,
   )
