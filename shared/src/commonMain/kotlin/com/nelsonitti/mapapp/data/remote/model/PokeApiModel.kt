package com.nelsonitti.mapapp.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
internal data class PokemonListResponseDto(
    val count: Int,
    val results: List<PokemonResultDto>
)

@Serializable
internal data class PokemonResultDto(
    val name: String,
    val url: String
)

@Serializable
internal data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<PokemonTypeSlotDto>
)

@Serializable
internal data class PokemonTypeSlotDto(
    val slot: Int,
    val type: PokemonTypeDto
)

@Serializable
internal data class PokemonTypeDto(
    val name: String
)