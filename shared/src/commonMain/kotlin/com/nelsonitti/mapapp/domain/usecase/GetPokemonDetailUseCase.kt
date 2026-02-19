package com.nelsonitti.mapapp.domain.usecase

import com.nelsonitti.mapapp.domain.model.PokemonDetail
import com.nelsonitti.mapapp.domain.repository.PokemonRepository

class GetPokemonDetailUseCase(private val repository: PokemonRepository) {
    suspend operator fun invoke(name: String): Result<PokemonDetail> {
        return repository.getPokemonDetail(name)
    }
}