package com.starshines.botwcompendium.ui.screen.category_list

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.generated.destinations.EntryListScreenDestination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.ui.composables.EntryListItem
import com.starshines.botwcompendium.ui.mapper.displayName
import com.starshines.botwcompendium.ui.mapper.icon
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme


@Composable
@Destination<RootGraph>(start = true)
fun CategoryListScreen(
    navigator: DestinationsNavigator,
    viewModel: CategoryListViewModel = hiltViewModel(),
) {
    Content(
        state = viewModel.state,
        onCategoryClick = { category ->
            navigator.navigate(EntryListScreenDestination(category = category))
        }
    )
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun Content(
    state: CategoryListState,
    onCategoryClick: (Category) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "BotW Compendium"
                    )
                }
            )

        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            item {
                HorizontalDivider()
            }

            items(
                count = state.categories.count()
            ) { index ->
                val category = state.categories[index]

                EntryListItem(
                    text = category.displayName(),
                    image = {
                        Icon(
                            imageVector = category.icon,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onCategoryClick(category)
                        }
                        .padding(16.dp)
                )

                HorizontalDivider()
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CategoryListScreenPreview() {
    BotwCompendiumTheme {
        Content(
            state = CategoryListState(),
            onCategoryClick = { },
        )
    }
}
