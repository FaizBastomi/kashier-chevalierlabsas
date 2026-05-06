package org.chevalierlabsas.kashier.home.data.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class PostItemRequest(

	@SerialName("price")
	val price: Double,

	@SerialName("name")
	val name: String,

	@SerialName("userId")
	val userId: String
)
