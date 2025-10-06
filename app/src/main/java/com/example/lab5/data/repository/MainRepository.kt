package com.example.lab5.data.repository

import com.example.lab5.data.model.PokeListResponse
import com.example.lab5.data.model.PokemonDetail

interface MainRepository {
    suspend fun getFirst100(): Result<PokeListResponse>
    suspend fun getDetail(name: String): Result<PokemonDetail>
}
