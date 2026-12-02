package com.example.lab1_thing.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val address: AddressDto
)

@Serializable
data class AddressDto(
    val city: String
)