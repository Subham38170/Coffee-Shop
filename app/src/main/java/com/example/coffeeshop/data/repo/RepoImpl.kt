package com.example.coffeeshop.data.repo

import com.example.coffeeshop.domain.repo.Repo
import kotlinx.coroutines.flow.Flow

class RepoImpl: Repo {
    override suspend fun getPopularCoffes(): Flow<ERROR> {
        TODO("Not yet implemented")
    }
}