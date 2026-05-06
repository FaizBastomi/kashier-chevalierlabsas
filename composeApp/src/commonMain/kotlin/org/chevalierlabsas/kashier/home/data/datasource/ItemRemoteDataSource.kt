package org.chevalierlabsas.kashier.home.data.datasource

import org.chevalierlabsas.kashier.home.data.dto.ItemsItem
import org.chevalierlabsas.kashier.home.data.dto.PostItemRequest

interface ItemRemoteDataSource {
    suspend fun getItems(userId: Int): Result<List<ItemsItem>>
    suspend fun updateItem(id: Int, request: PostItemRequest): Result<Boolean>
    suspend fun postItem(request: PostItemRequest): Result<Boolean>
    suspend fun deleteItem(id: Int): Result<Boolean>
}