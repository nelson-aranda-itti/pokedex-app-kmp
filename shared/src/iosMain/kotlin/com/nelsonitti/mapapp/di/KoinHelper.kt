package com.nelsonitti.mapapp.di

import com.nelsonitti.mapapp.presentation.viewmodel.PokemonDetailViewModel
import com.nelsonitti.mapapp.presentation.viewmodel.PokemonListViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.context.startKoin

fun startKoinIos() = initKoin {}

class KoinHelper : KoinComponent {
    private val pokemonListViewModel: PokemonListViewModel by inject()
    private val pokemonDetailViewModel: PokemonDetailViewModel by inject()

    fun getPokemonListViewModel() = pokemonListViewModel
    fun getPokemonDetailViewModel() = pokemonDetailViewModel
}
