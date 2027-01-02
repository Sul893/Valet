package com.example.valet.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.ui.NavDisplay

@Composable
fun MainNavigation(){

    val backStack = remember { mutableStateListOf<Any>() }
    NavDisplay(
        backStack = backStack,
        entryProvider = {
            TODO("добавить сюда все расширяющие EntryProviderStore функции")
        }
    )
}
