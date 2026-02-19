package com.nelsonitti.mapapp.domain.model

data class Pokemon(val id: Int, val name: String, val imageUrl: String)
data class PokemonDetail(val id: Int, val name: String, val height: Int, val weight: Int, val types: List<String>)