package tn.esprit.gamerapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import tn.esprit.gamerapp.R
import tn.esprit.gamerapp.database.MyDatabase
import tn.esprit.gamerapp.models.Game
import tn.esprit.gamerapp.ui.theme.GamerAppTheme
import tn.esprit.gamerapp.ui.theme.RedPrimary

/**
 * Store screen listing available games and allowing user to add to cart (bookmarks DB).
 */
@Composable
fun StoreScreen(snackbarHostState: SnackbarHostState) {

    val games = listOf(
        Game(title = "Red Dead Redemption 2", console = "Xbox Games", price = 70.0f, imageRes = R.drawable.rdr2),
        Game(title = "Grand Theft Auto 5", console = "PS4 Games", price = 30.0f, imageRes = R.drawable.gta5),
        Game(title = "The Legend of Zelda", console = "Nintendo Switch", price = 80.0f, imageRes = R.drawable.zelda),
        Game(title = "God of War Ragnarok", console = "PS4 Games", price = 65.0f, imageRes = R.drawable.god_of_war),

        )
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(games) { game ->
            GameCard(game, snackbarHostState)
        }
    }
}


@Composable
fun GameCard(game: Game, snackbarHostState: SnackbarHostState) {
    val ctx = LocalContext.current
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,
                modifier = Modifier
                    .height(150.dp)
                    .width(100.dp),
                contentScale = ContentScale.FillBounds
            )

            Column(
                Modifier
                    .padding(horizontal = 16.dp)
                    .weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(game.title, fontWeight = FontWeight.Bold, color = RedPrimary)
                Text(game.console, style = MaterialTheme.typography.bodyMedium)
                Text("${game.price} $", fontWeight = FontWeight.Medium)
            }

            IconButton(onClick = {
                // Check if game exists (by title) and insert if missing
                val gameToAdd = MyDatabase.getInstance(ctx).gameDAO().getGameByTitle(game.title)
                val message = if (gameToAdd != null) "Game already in cart" else "Game added to cart"
                if (gameToAdd == null) {
                    MyDatabase.getInstance(ctx).gameDAO().insert(game)
                }
                CoroutineScope(Dispatchers.IO).launch {
                    snackbarHostState.showSnackbar(message) // Show result feedback
                }
            }) {
                Icon(painterResource(R.drawable.ic_cart), contentDescription = "Buy", tint = RedPrimary)
            }
        }
    }
}

@Preview
@Composable
fun StoreScreenPreview() {
    GamerAppTheme(dynamicColor = false) {
        StoreScreen(SnackbarHostState())
    }
}