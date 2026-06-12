package com.example.shoppinglist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.shoppinglist.ui.ShoppingListScreen
import com.example.shoppinglist.ui.ShoppingViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ShoppingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val items by viewModel.items.collectAsState()
            val isDarkTheme by viewModel.isDarkTheme.collectAsState(initial = false)

            MaterialTheme(
                colorScheme = if (isDarkTheme) darkColorScheme() else lightColorScheme()
            ) {
                ShoppingListScreen(
                    items = items,
                    isDarkTheme = isDarkTheme,
                    onAddItem = viewModel::addItem,
                    onToggleItem = viewModel::toggleItem,
                    onDeleteItem = viewModel::deleteItem,
                    onToggleTheme = viewModel::setDarkTheme
                )
            }
        }
    }
}
