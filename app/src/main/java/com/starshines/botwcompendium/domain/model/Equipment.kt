package com.starshines.botwcompendium.domain.model

data class Equipment(
    override val name: String,
    override val id: Int,
    override val category: String,
    override val description: String,
    override val image: String,
    override val commonLocations: List<String>?,
    val damage: Int,
    val defense: Int,
) : Entry
