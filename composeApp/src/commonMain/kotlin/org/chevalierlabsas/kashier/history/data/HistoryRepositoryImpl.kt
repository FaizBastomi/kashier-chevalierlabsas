package org.chevalierlabsas.kashier.history.data

import org.chevalierlabsas.kashier.history.data.datasource.DummyHistoryDataSource
import org.chevalierlabsas.kashier.history.domain.History
import org.chevalierlabsas.kashier.history.domain.repository.HistoryRepository

class HistoryRepositoryImpl(private val datasource: DummyHistoryDataSource) : HistoryRepository {
    override suspend fun getHistories(): List<History> {
        return datasource.getHistories()
    }
}