package com.starshines.botwcompendium.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.starshines.botwcompendium.domain.model.Category
import com.starshines.botwcompendium.ui.mapper.icon
import com.starshines.botwcompendium.ui.theme.BotwCompendiumTheme

@Composable
fun EntryListItem(
    text: String,
    image: @Composable (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier,
    ) {

        image?.let {
            Box(
                contentAlignment = Alignment.Center,
            ) {
    it()
            }
        }

        Text(
            text = text
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EntryListItemPreview_NoImage() {
    BotwCompendiumTheme {
        Surface {
            EntryListItem(
                text = "Monsters"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun EntryListItemPreview() {
    BotwCompendiumTheme {
        Surface {
            EntryListItem(
                text = "Monsters",
                image = {
                    Icon(
                        imageVector = Category.MATERIALS.icon,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }
            )
        }
    }
}
