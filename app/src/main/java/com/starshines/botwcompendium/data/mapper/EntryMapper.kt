package com.starshines.botwcompendium.data.mapper

import com.starshines.botwcompendium.data.remote.dto.EntryDto
import com.starshines.botwcompendium.domain.model.Creature
import com.starshines.botwcompendium.domain.model.Entry
import com.starshines.botwcompendium.domain.model.Equipment
import com.starshines.botwcompendium.domain.model.Material
import com.starshines.botwcompendium.domain.model.Monster
import com.starshines.botwcompendium.domain.model.Treasure
import com.starshines.botwcompendium.util.toTitleCase

fun EntryDto.toEntry(): Entry {
    val name = this.name.toTitleCase()

    return when (this.category) {
        "monsters" -> {
            Monster(
                name = name,
                id = id,
                description = description,
                commonLocations = commonLocations,
                itemsDropped = drops,
                image = image,
            )
        }

        "equipment" -> {
            Equipment(
                name = name,
                id = id,
                description = description,
                image = image,
                commonLocations = commonLocations,
                damage = properties?.attack ?: 0,
                defense = properties?.defense ?: 0,
            )
        }

        "creatures" -> {
            Creature(
                name = name,
                id = id,
                description = description,
                image = image,
                commonLocations = commonLocations,
                edible = edible ?: false,
                heartsRecovered = heartsRecovered,
                itemsDropped = drops,
            )
        }

        "materials" -> {
            Material(
                name = name,
                id = id,
                description = description,
                image = image,
                commonLocations = commonLocations,
                heartsRecovered = heartsRecovered ?: 0f,
                cookingEffect = cookingEffect ?: "",
            )
        }

        "treasure" -> {
            Treasure(
                name = name,
                id = id,
                description = description,
                image = image,
                commonLocations = commonLocations,
                itemsDropped = drops
            )
        }

        else -> {
            throw NoWhenBranchMatchedException(message = "Invalid entry category received")
        }
    }
}
