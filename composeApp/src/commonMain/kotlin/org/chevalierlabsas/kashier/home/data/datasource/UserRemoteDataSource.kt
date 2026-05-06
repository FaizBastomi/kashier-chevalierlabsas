package org.chevalierlabsas.kashier.home.data.datasource

import org.chevalierlabsas.kashier.home.data.dto.CreateUserRequest
import org.chevalierlabsas.kashier.home.data.dto.CreateUserResponse

interface UserRemoteDataSource {
    suspend fun createUser(request: CreateUserRequest): Result<CreateUserResponse>
}