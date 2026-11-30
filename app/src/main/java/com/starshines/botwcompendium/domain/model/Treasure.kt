package com.starshines.botwcompendium.domain.model

data class Treasure(
    override val name: String,
    override val id: Int,
    override val description: String,
    override val image: String,
    override val commonLocations: List<String>?,
    val itemsDropped: List<String>?,
) : Entry
