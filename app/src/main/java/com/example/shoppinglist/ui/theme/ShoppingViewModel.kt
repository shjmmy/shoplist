package com.example.shoppinglist.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.data.ShoppingItem
import com.example.shoppinglist.data.ThemePreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ShoppingViewModel(application: Application) : AndroidViewModel(application) {

    private val themePrefs = ThemePreferences(application)

    private val _items = MutableStateFlow<List<ShoppingItem>>(emptyList())
    val items: StateFlow<List<ShoppingItem>> = _items.asStateFlow()

    val isDarkTheme = themePrefs.isDarkTheme

    fun addItem(name: String, quantity: Int) {
        if (name.isBlank()) return
        _items.value = _items.value + ShoppingItem(name = name.trim(), quantity = quantity)
    }

    fun toggleItem(id: Long) {
        _items.value = _items.value.map { item ->
            if (item.id == id) item.copy(isDone = !item.isDone) else item
        }
    }

    fun deleteItem(id: Long) {
        _items.value = _items.value.filter { it.id != id }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            themePrefs.setDarkTheme(enabled)
        }
    }
}
