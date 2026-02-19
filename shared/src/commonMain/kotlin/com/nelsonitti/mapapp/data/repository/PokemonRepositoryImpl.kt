package com.nelsonitti.mapapp.data.repository

import com.nelsonitti.mapapp.data.remote.model.PokemonDetailDto
import com.nelsonitti.mapapp.data.remote.model.PokemonListResponseDto
import com.nelsonitti.mapapp.data.remote.model.PokemonResultDto
import com.nelsonitti.mapapp.domain.model.Pokemon
import com.nelsonitti.mapapp.domain.model.PokemonDetail
import com.nelsonitti.mapapp.domain.repository.PokemonRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import org.koin.core.annotation.Single
import kotlin.Result.Companion.success

@Single
internal class PokemonRepositoryImpl(
    private val httpClient: HttpClient
) : PokemonRepository { // PokemonRepository es la interfaz del Dominio

    override suspend fun getPokemonList(limit: Int, offset: Int): Result<List<Pokemon>> {
        return try {
            // 1. Llamada a la API que retorna el DTO
            val response: PokemonListResponseDto = httpClient
                .get("pokemon?limit=$limit&offset=$offset")
                .body()

            // 2. Mapeo a modelos de Dominio puros
            val domainPokemons = response.results.map { it.toDomain() }

            success(domainPokemons)
        } catch (e: Exception) {
            // Aquí idealmente mapearíamos excepciones de Ktor a errores de nuestro Dominio
            Result.failure(e)
        }
    }



    override suspend fun getPokemonDetail(id: Int): Result<PokemonDetail> {
        return try {
            val response: PokemonDetailDto = httpClient.get("pokemon/$id").body()
            success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}


private fun PokemonResultDto.toDomain(): Pokemon {
    // La PokeAPI no da la imagen en la lista, hay que extraer el ID de la URL:
    // URL format: https://pokeapi.co/api/v2/pokemon/1/
    val id = url.trimEnd('/').substringAfterLast('/').toIntOrNull() ?: 0
    val imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"

    return Pokemon(
        id = id,
        name = name.replaceFirstChar { it.uppercase() },
        imageUrl = imageUrl
    )
}

private fun PokemonDetailDto.toDomain(): PokemonDetail {
    return PokemonDetail(
        id = id,
        name = name.replaceFirstChar { it.uppercase() },
        height = height,
        weight = weight,
        types = types.map { it.type.name.replaceFirstChar { char -> char.uppercase() } }
    )
}