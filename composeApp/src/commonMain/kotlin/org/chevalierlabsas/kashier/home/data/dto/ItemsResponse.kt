package org.chevalierlabsas.kashier.home.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItemsResponse(

    @SerialName("message")
    val message: String,

    @SerialName("items")
    val items: List<ItemsItem>,

    @SerialName("status")
    val status: Int
)