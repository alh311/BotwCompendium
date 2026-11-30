package com.starshines.botwcompendium.ui.screen.category_list

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

@HiltViewModel
class CategoryListViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(CategoryListState())
    val state = CategoryListState()
}
