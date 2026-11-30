package com.starshines.botwcompendium.domain.model

data class Creature(
    override val name: String,
    override val id: Int,
    override val description: String,
    override val image: String,
    override val commonLocations: List<String>?,
    val edible: Boolean,
    val heartsRecovered: Float?,
    val itemsDropped: List<String>?,
) : Entry
