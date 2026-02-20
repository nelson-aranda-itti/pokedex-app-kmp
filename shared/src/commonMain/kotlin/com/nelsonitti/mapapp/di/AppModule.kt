package com.nelsonitti.mapapp.di

import com.nelsonitti.mapapp.data.remote.createHttpClient
import com.nelsonitti.mapapp.data.repository.PokemonRepositoryImpl
import com.nelsonitti.mapapp.domain.repository.PokemonRepository
import com.nelsonitti.mapapp.domain.usecase.GetPokemonDetailUseCase
import com.nelsonitti.mapapp.domain.usecase.GetPokemonListUseCase
import com.nelsonitti.mapapp.presentation.viewmodel.PokemonDetailViewModel
import com.nelsonitti.mapapp.presentation.viewmodel.PokemonListViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<HttpClient> {
        HttpClient {
            defaultRequest {
                url("https://pokeapi.co/api/v2/")
            }
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                    isLenient = true
                })
            }
        }
    }
    single<PokemonRepository> { PokemonRepositoryImpl(get()) }
    factory { GetPokemonListUseCase(get()) }
    factory { GetPokemonDetailUseCase(get()) }
    viewModel { PokemonListViewModel(get()) }
    viewModel { PokemonDetailViewModel(get()) }
}
