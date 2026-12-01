package com.starshines.botwcompendium.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EntryDto(
    val name: String = "NULL",

    val id: Int = 0,

    val category: String = "",

    val description: String = "",

    val image: String = "",

    @SerialName("common_locations")
    val commonLocations: List<String>? = null,

    val drops: List<String>? = null,

    val properties: PropertiesDto? = null,

    @SerialName("hearts_recovered")
    val heartsRecovered: Float? = null,

    @SerialName("cooking_effect")
    val cookingEffect: String? = null,

    val edible: Boolean? = null,
)

@Serializable
data class PropertiesDto(
    val attack: Int = 0,
    val defense: Int = 0,
)
