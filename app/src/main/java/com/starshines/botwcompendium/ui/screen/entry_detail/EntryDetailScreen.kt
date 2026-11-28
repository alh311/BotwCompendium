package com.starshines.botwcompendium.ui.screen.entry_detail

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme

@Composable
fun EntryDetailScreen() {

}

@Preview(showSystemUi = true, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun EntryDetailScreenPreview() {
    BotwCompendiumTheme {
        EntryDetailScreen()
    }
}
