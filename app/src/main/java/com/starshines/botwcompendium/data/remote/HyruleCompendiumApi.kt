package com.starshines.botwcompendium.data.remote

import com.starshines.botwcompendium.data.mapper.toApiString
import com.starshines.botwcompendium.data.remote.dto.CompendiumCategoryResponse
import com.starshines.botwcompendium.domain.model.Category
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Singleton

@Singleton
class HyruleCompendiumApi(
    private val httpClient: HttpClient
) {
    suspend fun getCompendiumCategory(category: Category): CompendiumCategoryResponse =
        httpClient
            .get("category/" + category.toApiString())
            .body<CompendiumCategoryResponse>()
}
