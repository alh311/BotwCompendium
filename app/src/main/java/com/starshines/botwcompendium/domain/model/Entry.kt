package com.starshines.botwcompendium.domain.model

interface Entry {
    val name: String
    val id: Int
    val description: String
    val image: String
    val commonLocations: List<String>?
}
