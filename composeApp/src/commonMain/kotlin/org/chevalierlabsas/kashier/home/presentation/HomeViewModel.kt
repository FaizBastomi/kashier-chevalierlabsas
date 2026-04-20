package org.chevalierlabsas.kashier.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.chevalierlabsas.kashier.home.domain.Item
import org.chevalierlabsas.kashier.home.domain.repository.HomeRepository

class HomeViewModel(private val repository: HomeRepository) : ViewModel() {

    private val _userName = repository.getUser()
    private val _state = MutableStateFlow(HomeState())
    val state = combine(_state, _userName) { state, userName ->
        state.copy(userName = userName)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeState())

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnAddItem -> addItem(event.item)
            is HomeEvent.OnAllItemVisibilityChange -> setAllItemVisibility(event.isVisible)
            is HomeEvent.OnRemoveItem -> removeItem(event.item)
            HomeEvent.OnSaveTransaction -> saveTransaction()
            is HomeEvent.OnSearchQueryChange -> updateQuery(event.query)
            HomeEvent.OnSearchQuerySubmit -> search()
            is HomeEvent.OnSelectedItemVisibilityChange -> setSelectedItemVisibility(event.isVisible)
            is HomeEvent.OnShowBottomSheet -> showBottomSheet(event.show)
            HomeEvent.OnLoadData -> loadData()
            HomeEvent.CreateUserName -> createUser()
        }
    }

    private fun createUser() {
        viewModelScope.launch { repository.createUser() }
    }

    private fun loadData() {
        viewModelScope.launch {
            delay(2000)
            val data = repository.getItems()
            _state.update { it.copy(items = data) }
        }
    }

    private fun showBottomSheet(show: Boolean) {
        _state.update { it.copy(showBottomSheet = show) }
    }

    private fun addItem(item: Item) {
        _state.update {
            it.copy(
                selectedItems = it.selectedItems + item,
                totalPrice = it.totalPrice + item.price
            )
        }
    }

    private fun setAllItemVisibility(visible: Boolean) {
        _state.update { it.copy(showAllItem = visible) }
    }

    private fun saveTransaction() {
        TODO("Save Data to API.")
    }

    private fun removeItem(item: Item) {
        _state.update {
            it.copy(
                selectedItems = it.selectedItems - item,
                totalPrice = it.totalPrice - item.price
            )
        }
    }

    private fun setSelectedItemVisibility(visible: Boolean) {
        _state.update { it.copy(showSelectedItem = visible) }
    }

    private fun updateQuery(query: String) {
        _state.update { it.copy(searchQuery = query) }
        if (state.value.searchQuery.isBlank()) {
            loadData()
        } else {
            search()
        }
    }

    private fun search() {
        if (state.value.searchQuery.isNotBlank()) {
            _state.update {
                it.copy(
                    items = _state.value.items.filter { item ->
                        item.name.contains(_state.value.searchQuery, ignoreCase = true)
                    }
                )
            }
        } else {
            loadData()
        }
    }
}