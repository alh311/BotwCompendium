package com.starshines.botwcompendium.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CompendiumCategoryResponse(
    val data: List<EntryDto>
)
