package com.starshines.botwcompendium.ui.screen.category_list

import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.ui.mapper.displayName

data class CategoryListState(
    val categories: List<Category> = Category.entries.sortedBy { it.displayName() }
)
