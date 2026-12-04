package activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import au.com.woolworths.unicorn_factory.rick.RickAndMortyRepository
import au.com.woolworths.unicorn_factory.rickui.CharactersScreen
import au.com.woolworths.unicorn_factory.rickui.RickTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var names by mutableStateOf<List<String>?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RickTheme {
                CharactersScreen(names)
            }
        }
        lifecycleScope.launch { names = fetchCharacterNames() }
    }

    override fun onStop() {
        super.onStop()
    }

    override fun onResume() {
        super.onResume()
    }

    override fun onPause() {
        super.onPause()
    }

    private suspend fun fetchCharacterNames(): List<String> =
        runCatching {
            RickAndMortyRepository().getCharacterByName("rick")
                ?.mapNotNull { it?.characterFields?.let { c -> "${c.name} (${c.status}, ${c.species})" } }
        }.getOrNull().orEmpty()
}