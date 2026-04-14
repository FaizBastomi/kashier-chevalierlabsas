package org.chevalierlabsas.kashier.history.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.*
import org.chevalierlabsas.kashier.core.utils.formatMonthToIndonesian
import org.chevalierlabsas.kashier.history.data.datasource.DummyHistoryDataSource
import org.chevalierlabsas.kashier.history.domain.History
import org.chevalierlabsas.kashier.history.domain.repository.HistoryRepository
import kotlin.collections.groupBy
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class HistoryViewModel(private val repository: HistoryRepository) : ViewModel() {
    private val _state = MutableStateFlow(HistoryState())
    val state = _state.asStateFlow()

    fun onEvent(event: HistoryEvent) {
        when (event) {
            HistoryEvent.OnLoadData -> loadData()
        }
    }
    private fun loadData() {
        viewModelScope.launch {
            delay(2000)
            val data = repository.getHistories()
            _state.update { it.copy(histories = groupHistoryByDate(data)) }
        }
    }

    @OptIn(ExperimentalTime::class)
    private fun groupHistoryByDate(histories: List<History>): Map<String, List<History>> {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        today.minus(today.dayOfWeek.isoDayNumber - 1, DateTimeUnit.DAY)
        val startOfThisMonth = today.minus(today.day - 1, DateTimeUnit.DAY)
        val startOfLastMonth = startOfThisMonth.minus(1, DateTimeUnit.MONTH)

        return histories.groupBy { history ->
            when {
                history.date == today.toString() -> "Hari ini"
                history.date >= today.minus(1, DateTimeUnit.DAY).toString() -> "Minggu ini"
                history.date >= today.minus(1, DateTimeUnit.WEEK).toString() -> "Minggu lalu"
                history.date >= startOfThisMonth.toString() -> "Bulan ini"
                history.date >= startOfLastMonth.toString() -> {
                    startOfLastMonth.month.getDisplayName()
                }

                else -> {
                    val date = LocalDate.parse(history.date)
                    val monthName = date.month.getDisplayName()
                    "$monthName ${date.year}"
                }
            }
        }
    }

    private fun Month.getDisplayName(): String {
        return formatMonthToIndonesian(this.name.lowercase().replaceFirstChar { it.titlecase() })
    }
}