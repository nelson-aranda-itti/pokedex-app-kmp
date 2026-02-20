package com.nelsonitti.mapapp.di

import com.nelsonitti.mapapp.domain.repository.PokemonRepository
import com.nelsonitti.mapapp.domain.usecase.GetPokemonDetailUseCase
import com.nelsonitti.mapapp.domain.usecase.GetPokemonListUseCase
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Module

@Module
@ComponentScan("com.nelsonitti.mapapp")
class AppModule {

    @Factory
    fun provideGetPokemonListUseCase(repository: PokemonRepository): GetPokemonListUseCase {
        return GetPokemonListUseCase(repository)
    }

    @Factory
    fun provideGetPokemonDetailUseCase(repository: PokemonRepository): GetPokemonDetailUseCase {
        return GetPokemonDetailUseCase(repository)
    }
}