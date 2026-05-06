package org.chevalierlabsas.kashier.home.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItemsItem(

    @SerialName("createdAt")
    val createdAt: String,

    @SerialName("price")
    val price: Int,

    @SerialName("name")
    val name: String,

    @SerialName("id")
    val id: Int,

    @SerialName("updatedAt")
    val updatedAt: String
)