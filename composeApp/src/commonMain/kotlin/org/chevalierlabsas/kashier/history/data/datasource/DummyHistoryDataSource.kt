package org.chevalierlabsas.kashier.history.data.datasource

import org.chevalierlabsas.kashier.history.domain.History

interface DummyHistoryDataSource {
    fun getHistories(): List<History>
}