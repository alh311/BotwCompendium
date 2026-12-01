package com.starshines.botwcompendium.data.repository

import com.starshines.botwcompendium.data.mapper.toEntry
import com.starshines.botwcompendium.data.remote.HyruleCompendiumApi
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.domain.model.Entry
import com.starshines.botwcompendium.domain.repository.EntryRepository
import com.starshines.botwcompendium.domain.util.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EntryRepositoryImpl @Inject constructor(
    private val api: HyruleCompendiumApi,
) : EntryRepository {

    override suspend fun getEntries(category: Category): Response<List<Entry>> {
        return try {
            Response.Success(
                data = api.getCompendiumCategory(category)
                    .data
                    .map { it.toEntry() }
                    .sortedBy { it.name }
            )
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
}
