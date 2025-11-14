package com.example.coffeeshop.domain.repo

import kotlinx.coroutines.flow.Flow

interface  Repo {

    suspend fun getPopularCoffes(): Flow<>

}