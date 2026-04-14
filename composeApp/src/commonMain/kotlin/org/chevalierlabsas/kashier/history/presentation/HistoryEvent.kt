package org.chevalierlabsas.kashier.history.presentation

sealed interface HistoryEvent {
    data object OnLoadData: HistoryEvent
}