package com.example.valet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.valet.ui.theme.ValetTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val entryProvider = entryProvider<Unit> {
            TODO("сюда надо будет добавлять функции, расширяющие EntryProviderScope. " +
                    "их мы будет получать через feature:impl")
        }

        setContent {
            ValetTheme {
                NavDisplay(
                    entryProvider = entryProvider
                ){

                }
            }
        }
    }
}
