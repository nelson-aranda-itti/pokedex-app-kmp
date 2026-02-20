package com.nelsonitti.mapapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nelsonitti.mapapp.domain.model.Pokemon
import com.nelsonitti.mapapp.domain.usecase.GetPokemonListUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinViewModel

data class PokemonListUiState(val isLoading: Boolean = true, val pokemons: List<Pokemon> = emptyList(), val error: String? = null)

@KoinViewModel
class PokemonListViewModel( private val getPokemonListUseCase: GetPokemonListUseCase) : ViewModel() {

    private val _state = MutableStateFlow(PokemonListUiState());
    val state: StateFlow<PokemonListUiState> = _state.asStateFlow();

    init{
        loadPokemons()
    }

    fun loadPokemons() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            getPokemonListUseCase().onSuccess { pokemons ->
                _state.value = _state.value.copy(isLoading = false, pokemons = pokemons)
            }.onFailure { error ->
                _state.value = _state.value.copy(isLoading = false, error = error.message ?: "Unknown error")
            }
        }
    }

}