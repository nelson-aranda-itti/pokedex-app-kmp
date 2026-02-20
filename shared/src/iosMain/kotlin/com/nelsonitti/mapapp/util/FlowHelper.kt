package com.nelsonitti.mapapp.util

import com.nelsonitti.mapapp.presentation.viewmodel.PokemonDetailUiState
import com.nelsonitti.mapapp.presentation.viewmodel.PokemonDetailViewModel
import com.nelsonitti.mapapp.presentation.viewmodel.PokemonListUiState
import com.nelsonitti.mapapp.presentation.viewmodel.PokemonListViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import androidx.lifecycle.viewModelScope

class FlowHelper {
    fun observeListState(
        viewModel: PokemonListViewModel,
        onChange: (PokemonListUiState) -> Unit
    ): Closeable {
        val job = viewModel.state.onEach { onChange(it) }.launchIn(viewModel.viewModelScope)
        return object : Closeable {
            override fun close() {
                job.cancel()
            }
        }
    }

    fun observeDetailState(
        viewModel: PokemonDetailViewModel,
        onChange: (PokemonDetailUiState) -> Unit
    ): Closeable {
        val job = viewModel.state.onEach { onChange(it) }.launchIn(viewModel.viewModelScope)
        return object : Closeable {
            override fun close() {
                job.cancel()
            }
        }
    }
}
