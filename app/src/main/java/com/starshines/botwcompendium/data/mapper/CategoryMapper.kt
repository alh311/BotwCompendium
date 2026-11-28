package com.starshines.botwcompendium.data.mapper

import com.starshines.botwcompendium.domain.model.Category

fun Category.toApiString(): String {
    return when (this) {
        Category.MONSTERS -> "monsters"
        Category.EQUIPMENT -> "equipment"
        Category.CREATURES -> "creatures"
        Category.MATERIALS -> "materials"
        Category.TREASURE -> "treasure"
    }
}
