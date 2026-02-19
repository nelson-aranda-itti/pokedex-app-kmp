package com.nelsonitti.mapapp.domain.repository

import com.nelsonitti.mapapp.domain.model.Pokemon
import com.nelsonitti.mapapp.domain.model.PokemonDetail

interface PokemonRepository {
    suspend fun getPokemonList(limit: Int, offset: Int): Result<List<Pokemon>>
    suspend fun getPokemonDetail(id: Int): Result<PokemonDetail>
}