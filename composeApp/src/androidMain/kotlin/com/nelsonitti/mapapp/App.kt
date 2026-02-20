package com.nelsonitti.mapapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.nelsonitti.mapapp.presentation.navigation.PokemonNavigation

@Composable
@Preview
fun App() {
    MaterialTheme {
        PokemonNavigation()
    }
}