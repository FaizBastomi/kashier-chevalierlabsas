package org.chevalierlabsas.kashier.home.data

import org.chevalierlabsas.kashier.home.data.datasource.DummyDataSource
import org.chevalierlabsas.kashier.home.domain.Item
import org.chevalierlabsas.kashier.home.domain.repository.HomeRepository

class HomeRepositoryImpl(private val dataSource: DummyDataSource): HomeRepository {
    override suspend fun getItems(): List<Item> {
        return dataSource.getData()
    }

    override suspend fun postItem(item: Item): Result<Boolean> {
        TODO("Not yet implemented")
    }

    override suspend fun deleteItem(id: Int): Result<Boolean> {
        TODO("Not yet implemented")
    }

    override suspend fun putItem(item: Item): Result<Boolean> {
        TODO("Not yet implemented")
    }

    override suspend fun postTransaction(): Result<Boolean> {
        TODO("Not yet implemented")
    }
}