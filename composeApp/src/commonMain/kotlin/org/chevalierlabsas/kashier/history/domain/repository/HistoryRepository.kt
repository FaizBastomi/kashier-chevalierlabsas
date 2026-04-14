package org.chevalierlabsas.kashier.history.domain.repository

import org.chevalierlabsas.kashier.history.domain.History

interface HistoryRepository {
    suspend fun getHistories(): List<History>
}