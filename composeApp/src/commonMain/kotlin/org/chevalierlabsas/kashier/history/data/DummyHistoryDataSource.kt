package org.chevalierlabsas.kashier.history.data

import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.todayIn
import org.chevalierlabsas.kashier.history.domain.History
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class DummyHistoryDataSource {
    val today = Clock.System.todayIn(TimeZone.currentSystemDefault())

    fun getHistories(): List<History> {
        return listOf(
            History(
                date = today.toString(),
                totalItems = 2,
                totalPrices = 100000.0,
            ),
            History(
                date = today.minus(1, DateTimeUnit.DAY).toString(),
                totalItems = 1,
                totalPrices = 200000.0,
            ),
            History(
                date = today.minus(6, DateTimeUnit.DAY).toString(),
                totalItems = 3,
                totalPrices = 700000.0
            ),
            History(
                date = today.minus(2, DateTimeUnit.WEEK).toString(),
                totalItems = 5,
                totalPrices = 1100000.0
            ),
            History(
                date = today.minus(1, DateTimeUnit.MONTH).toString(),
                totalItems = 1,
                totalPrices = 100000.0
            ),
            History(
                date = today.minus(1, DateTimeUnit.YEAR).toString(),
                totalItems = 4,
                totalPrices = 750000.0
            )
        )
    }
}