package com.starshines.botwcompendium.ui.screen.entry_list

import com.starshines.botwcompendium.domain.model.Entry

data class EntryListState(
    val isLoading: Boolean = false,
    val entries: List<Entry> = emptyList(),
    val errorMessage: String? = null,
)
