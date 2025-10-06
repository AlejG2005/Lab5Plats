package com.example.lab5.data.repository

import com.example.lab5.data.model.PokeListResponse
import com.example.lab5.data.model.PokemonDetail
import com.example.lab5.data.remote.RetrofitClient

class MainRepositoryImpl : MainRepository {
    private val api = RetrofitClient.api

    override suspend fun getFirst100(): Result<PokeListResponse> = runCatching {
        api.getPokemonList(limit = 100)
    }

    override suspend fun getDetail(name: String): Result<PokemonDetail> = runCatching {
        api.getPokemonDetail(name)
    }
}


