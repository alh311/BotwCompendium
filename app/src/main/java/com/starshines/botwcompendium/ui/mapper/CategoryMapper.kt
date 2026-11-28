package com.starshines.botwcompendium.ui.mapper

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.Diamond
import androidx.compose.material.icons.outlined.Grass
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.intl.Locale
import com.starshines.botwcompendium.domain.model.Category

fun Category.displayName(): String {
    return name
        .lowercase()
        .capitalize(locale = Locale.current)
}

val Category.icon: ImageVector
get() = when (this) {
    Category.MONSTERS -> Icons.Default.Pets
    Category.EQUIPMENT -> Icons.Outlined.Shield
    Category.CREATURES -> Icons.Outlined.BugReport
    Category.MATERIALS -> Icons.Outlined.Grass
    Category.TREASURE -> Icons.Outlined.Diamond
}
