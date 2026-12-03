package com.starshines.botwcompendium.ui.screen.entry_list

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.generated.destinations.EntryDetailScreenDestination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.domain.model.Entry
import com.starshines.botwcompendium.domain.model.Monster
import com.starshines.botwcompendium.ui.composables.EntryListItem
import com.starshines.botwcompendium.ui.mapper.displayName
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme


@Composable
@Destination<RootGraph>
fun EntryListScreen(
    category: Category,
    viewModel: EntryListViewModel = hiltViewModel(),
    navigator: DestinationsNavigator,
) {
    val state by viewModel.state.collectAsState()

    Content(
        category = category,
        state = state,
        onNavigateBack = {
            navigator.popBackStack()
        },
        onEntryClick = { entry ->
            navigator.navigate(EntryDetailScreenDestination(category = category, entryId = entry.id))
        }
    )
}


@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun Content(
    category: Category,
    state: EntryListState,
    onNavigateBack: () -> Unit,
    onEntryClick: (Entry) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = category.displayName())
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            item {
                HorizontalDivider()
            }

            if (!state.errorMessage.isNullOrBlank()) {
                item {
                    Text(
                        text = state.errorMessage,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                return@LazyColumn
            }

            items(count = state.entries.count()) { index ->
                val entry = state.entries[index]
                EntryListItem(
                    text = entry.name,
                    image = {
                        AsyncImage(
                            model = entry.image,
                            contentDescription = null,
                            modifier = Modifier
                                .size(128.dp)
                                .padding(end = 8.dp)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable{
                            onEntryClick(entry)
                        }
                        .padding(4.dp)
                )

                HorizontalDivider()
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun EntryListScreenPreview() {
    BotwCompendiumTheme {
        Content(
            category = Category.MATERIALS,
            state = EntryListState(
                entries = listOf(
                    Monster(
                        name = "Monster",
                        id = 0,
                        description = "",
                        image = "",
                        commonLocations = null,
                        itemsDropped = null,
                    ),
                    Monster(
                        name = "Big Monster",
                        id = 0,
                        description = "",
                        image = "",
                        commonLocations = null,
                        itemsDropped = null,
                    )
                ),
            ),
            onNavigateBack = { },
            onEntryClick = { },
        )
    }
}

@Preview(showSystemUi = true, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun EntryListScreenPreview_Error() {
    BotwCompendiumTheme {
        Content(
            category = Category.MATERIALS,
            state = EntryListState(errorMessage = "I am Error!"),
            onNavigateBack = { },
            onEntryClick = { },
        )
    }
}
