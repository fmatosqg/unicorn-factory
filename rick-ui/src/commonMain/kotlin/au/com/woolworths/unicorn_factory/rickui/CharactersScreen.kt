package au.com.woolworths.unicorn_factory.rickui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CharactersScreen(names: List<String>?, modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp)) {
        if (names == null) {
            Text("Loading…")
        } else {
            LazyColumn {
                items(names) { CharacterCard(it, "", Modifier.padding(vertical = 4.dp)) }
            }
        }
    }
}

private data class Character(val name: String, val description: String)


// task 3: practice from our "data class" lesson, and change the signature of this method to
// private fun CharacterCard(character: Character, modifier: Modifier = Modifier)
@Composable
private fun CharacterCard(name: String, description: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(60),
        border = BorderStroke(12.dp, MaterialTheme.colorScheme.primary),
    ) {
        Column(Modifier.padding(12.dp).padding(horizontal = 12.dp, vertical = 12.dp)) {
            Text(
                name,
//                textAlign = TextAlign.Center
            )


            if (description.isNotEmpty()) {
                Text(
                    "hell wolrd\ntag", style = MaterialTheme.typography.bodySmall,

                    textAlign = TextAlign.Right
                )
            }
        }
    }
}

// task 1: make the border red, or any other color you like.
// tip: you must see the preview inside android studio to verify it.
@Preview(showBackground = true)
@Composable
private fun CharacterCardPreview1() {
    RickTheme {
        CharacterCard("Rick Sanchez (Alive, Human)", "", Modifier.padding(16.dp))
    }
}

// task 2: why is preview this not taking the color from the theme?
@Preview(showBackground = true)
@Composable
private fun CharacterCardWithDescriptionPreview2() {
    MaterialTheme(colorScheme = RickColors) {
        CharacterCard("Rick Sanchez", "(Alive, Human)", Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun CharactersScreenPreview3() {

    CharactersScreen(listOf("Rick Sanchez (Alive, Human)", "Evil Rick (Dead, Human)"))

}
