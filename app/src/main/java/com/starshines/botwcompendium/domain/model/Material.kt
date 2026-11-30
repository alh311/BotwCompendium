package com.starshines.botwcompendium.domain.model

data class Material(
    override val name: String,
    override val id: Int,
    override val description: String,
    override val image: String,
    override val commonLocations: List<String>?,
    val heartsRecovered: Float,
    val cookingEffect: String,
) : Entry
