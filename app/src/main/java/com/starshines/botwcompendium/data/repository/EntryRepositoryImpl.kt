package com.starshines.botwcompendium.data.repository

import com.starshines.botwcompendium.data.mapper.toEntry
import com.starshines.botwcompendium.data.remote.HyruleCompendiumApi
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.domain.model.Entry
import com.starshines.botwcompendium.domain.repository.EntryRepository
import com.starshines.botwcompendium.domain.util.Response
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EntryRepositoryImpl @Inject constructor(
    private val api: HyruleCompendiumApi,
) : EntryRepository {

    private var cachedEntries: MutableMap<Category, Map<Int, Entry>> = mutableMapOf()
    private val mutex = Mutex()

    override suspend fun getEntries(
        category: Category,
        forceRefresh: Boolean
    ): Response<List<Entry>> {
        return try {

            if (forceRefresh || cachedEntries[category] == null) {
                val entries = api.getCompendiumCategory(category)
                    .data
                    .map { it.toEntry() }

                mutex.withLock {
                    cachedEntries[category] = entries.associateBy { it.id }
                }
            }

            val entries = cachedEntries[category]?.values?.sortedBy { it.name } ?: emptyList()
            Response.Success(data = entries)
        } catch (e: NoWhenBranchMatchedException) {
            Response.Error(
                message = e.message ?: "Invalid category type",
                throwable = e,
            )
        } catch (e: Exception) {
            Response.Error(
                message = e.localizedMessage ?: "Unknown API error.",
                throwable = e,
            )
        }
    }

    override suspend fun getEntryById(category: Category, id: Int): Response<Entry> {

        val entry = cachedEntries[category]?.get(id)
        entry?.let {
            return Response.Success(data = it)
        }

        return Response.Error(message = "Entry with category and ID does not exist.")
    }
}
