package org.chevalierlabsas.kashier.home.domain.repository

import kotlinx.coroutines.flow.Flow
import org.chevalierlabsas.kashier.home.domain.Item

interface HomeRepository {
    suspend fun getItems(): List<Item>
    suspend fun postItem(item: Item): Result<Boolean>
    suspend fun deleteItem(id: Int): Result<Boolean>
    suspend fun putItem(item: Item): Result<Boolean>
    suspend fun postTransaction(): Result<Boolean>
    suspend fun createUser()
    fun getUser(): Flow<String>
}