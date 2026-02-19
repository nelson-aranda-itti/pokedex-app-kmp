package com.nelsonitti.mapapp.domain.usecase

import com.nelsonitti.mapapp.domain.model.Pokemon
import com.nelsonitti.mapapp.domain.repository.PokemonRepository

class GetPokemonListUseCase(private val repository: PokemonRepository) {
    suspend operator fun invoke(limit: Int = 20, offset: Int = 0): Result<List<Pokemon>> {
        return repository.getPokemonList(limit, offset)
    }
}