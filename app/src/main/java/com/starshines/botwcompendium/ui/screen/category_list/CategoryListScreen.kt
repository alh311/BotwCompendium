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
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.generated.destinations.EntryListScreenDestination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.ramcosta.composedestinations.navigation.EmptyDestinationsNavigator
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.ui.composables.EntryListItem
import com.starshines.botwcompendium.ui.mapper.displayName
import com.starshines.botwcompendium.ui.mapper.icon
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Destination<RootGraph>(start = true)
fun CategoryListScreen(
    navigator: DestinationsNavigator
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
                count = Category.entries.count()
            ) { index ->
                val category = Category.entries[index]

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
navigator.navigate(EntryListScreenDestination(category = category))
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
        CategoryListScreen(
            navigator = EmptyDestinationsNavigator
        )
    }
}
