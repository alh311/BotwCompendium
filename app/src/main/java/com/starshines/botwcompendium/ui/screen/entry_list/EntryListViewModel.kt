package com.starshines.botwcompendium.ui.screen.entry_list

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
class EntryListViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val repository: EntryRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(EntryListState())
    val state = _state.asStateFlow()

    init {
        _state.update {
            it.copy(isLoading = true)
        }
        viewModelScope.launch {
            val category: Category = savedStateHandle[CATEGORY_PARAM] ?: return@launch
            when(val result = repository.getEntries(category = category)) {
                is Response.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            entries = result.data,
                            errorMessage = null,
                        )
                    }
                }
                is Response.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            entries = emptyList(),
                            errorMessage = result.message,
                        )
                    }
                }
                else -> Unit
            }
        }
    }

    companion object {
        private const val CATEGORY_PARAM = "category"
    }
}
