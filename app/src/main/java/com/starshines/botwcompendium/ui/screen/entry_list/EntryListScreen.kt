package com.starshines.botwcompendium.ui.screen.entry_list

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryListScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "<Category Name>")
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)


        ) { }
    }
}

@Preview(showSystemUi = true, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun EntryListScreenPreview() {
    BotwCompendiumTheme {
        EntryListScreen()
    }
}
