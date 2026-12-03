package com.starshines.botwcompendium.ui.screen.entry_detail

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.domain.model.Monster
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme

@Composable
@Destination<RootGraph>
fun EntryDetailScreen(
    category: Category,
    entryId: Int,
    viewModel: EntryDetailViewModel = hiltViewModel(),
    navigator: DestinationsNavigator,
) {

    val state by viewModel.state.collectAsState()

    Content(
        state = state,
        onNavigateBack = {
            navigator.popBackStack()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Content(
    state: EntryDetailState,
    onNavigateBack: () -> Unit,
) {
    val entry = state.entry ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = entry.name
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            AsyncImage(
                model = entry.image,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth()
                    .aspectRatio(1f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = entry.description,
                fontStyle = FontStyle.Italic,
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Common Locations:",
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = entry
                    .commonLocations?.joinToString(separator = "\n") { "• $it" } ?: "N/A"
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ContentPreview() {
    BotwCompendiumTheme {
        Content(
            state = EntryDetailState(
                entry = Monster(
                    name = "Monster",
                    id = 0,
                    description = "Big scary monster.",
                    image = "",
                    commonLocations = listOf("Somewhere"),
                    itemsDropped = listOf("eyeball", "claw")
                )
            ),
            onNavigateBack = { },
        )
    }
}
