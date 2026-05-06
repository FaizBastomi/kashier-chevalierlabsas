package org.chevalierlabsas.kashier.home.data.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CreateUserRequest(

	@SerialName("name")
	val name: String
)
