package com.starshines.botwcompendium.domain.repository

import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.domain.model.Entry
import com.starshines.botwcompendium.domain.util.Response

interface EntryRepository {

    suspend fun getEntries(
        category: Category,
        forceRefresh: Boolean = false,
    ): Response<List<Entry>>

    suspend fun getEntryById(
        category: Category,
        id: Int,
    ): Response<Entry>
}
