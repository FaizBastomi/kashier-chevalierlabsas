package org.chevalierlabsas.kashier.home.presentation

import org.chevalierlabsas.kashier.home.domain.Item

data class HomeState(
    val searchQuery: String = "", // Tambahkan state searchQuery untuk search bar
    val showSelectedItem: Boolean = true,
    val showAllItem: Boolean = true,
    val showBottomSheet: Boolean = false,
    val itemId: Int = 0,
    val itemName: String = "",
    val itemPrice: String = "",
    val items: List<Item> = emptyList(),
    val selectedItems: List<Item> = emptyList(),
    val totalPrice: Double = 0.0,
    val userName: String = ""
)
