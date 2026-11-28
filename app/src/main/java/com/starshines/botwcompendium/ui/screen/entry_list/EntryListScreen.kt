package com.starshines.botwcompendium.ui.screen.entry_list

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.ramcosta.composedestinations.navigation.EmptyDestinationsNavigator
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.ui.composables.EntryListItem
import com.starshines.botwcompendium.ui.mapper.displayName
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Destination<RootGraph>
fun EntryListScreen(
    category: Category,
    navigator: DestinationsNavigator,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = category.displayName())
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navigator.popBackStack()
                        }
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

            item {
                EntryListItem(
                    text = "Temp",
modifier = Modifier.padding(16.dp)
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
        EntryListScreen(
            category = Category.MATERIALS,
            navigator = EmptyDestinationsNavigator,
        )
    }
}
