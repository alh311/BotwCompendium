package com.starshines.botwcompendium.ui.screen.entry_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.domain.repository.EntryRepository
import com.starshines.botwcompendium.domain.util.Response
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EntryDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    repository: EntryRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(EntryDetailState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val category: Category = savedStateHandle[CATEGORY_PARAM] ?: return@launch
            val entryId: Int = savedStateHandle[ENTRY_ID_PARAM] ?: return@launch
            when (val response = repository.getEntryById(category = category, id = entryId)) {
                is Response.Success -> {
                    _state.update {
                        it.copy(entry = response.data)
                    }
                }

                else -> Unit
            }
        }
    }

    companion object {
        private const val CATEGORY_PARAM = "category"
        private const val ENTRY_ID_PARAM = "entryId"
    }
}
