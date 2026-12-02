package com.example.lab1_thing.api

import com.example.lab1_thing.dto.PostDto
import com.example.lab1_thing.dto.UserDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class AppKtorApi(private val httpClient: HttpClient) {

    suspend fun getUsers(): Result<List<UserDto>> = runCatching {
        httpClient.get("users").body()
    }

    suspend fun getPosts(): Result<List<PostDto>> = runCatching {
        httpClient.get("posts").body()
    }
}
