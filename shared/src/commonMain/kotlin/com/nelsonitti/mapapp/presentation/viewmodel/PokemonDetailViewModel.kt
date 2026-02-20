package com.nelsonitti.mapapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nelsonitti.mapapp.domain.model.PokemonDetail
import com.nelsonitti.mapapp.domain.usecase.GetPokemonDetailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinViewModel

data class PokemonDetailUiState(val isLoading: Boolean = true, val pokemon: PokemonDetail? = null, val error: String? = null)

@KoinViewModel
class PokemonDetailViewModel(
    private val getPokemonDetailUseCase: GetPokemonDetailUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PokemonDetailUiState());
    val state: StateFlow<PokemonDetailUiState> = _state.asStateFlow();

    fun loadPokemon(id: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            getPokemonDetailUseCase(id).onSuccess { pokemon ->
                _state.value = _state.value.copy(isLoading = false, pokemon = pokemon)
            }.onFailure { error ->
                _state.value = _state.value.copy(isLoading = false, error = error.message ?: "Unknown error")
            }
        }
    }

}