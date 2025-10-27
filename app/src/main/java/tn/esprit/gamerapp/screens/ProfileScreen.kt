package tn.esprit.gamerapp.screens

import android.content.Context
import androidx.compose.animation.core.TweenSpec
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tn.esprit.gamerapp.R
import tn.esprit.gamerapp.database.MyDatabase
import tn.esprit.gamerapp.models.Game
import tn.esprit.gamerapp.ui.theme.GamerAppTheme
import tn.esprit.gamerapp.ui.theme.RedPrimary
import tn.esprit.gamerapp.utils.getEmail

/**
 * Profile screen showing basic user info and a list of bookmarked games from Room.
 */
@Composable
fun ProfileScreen() {
    val ctx = LocalContext.current
    // Snapshot-state list backed by current DB content for dynamic UI updates
    val favGames = remember {
        mutableStateListOf<Game>().apply {
            addAll(MyDatabase.getInstance(ctx).gameDAO().getAllGames()) // Load initial bookmarks
        }
    }
    val email = getEmail(ctx)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = null,
            modifier = Modifier.size(100.dp),
            tint = Color.LightGray
        )
        Spacer(Modifier.height(8.dp))
        Text(email.substringBefore("@"), fontWeight = FontWeight.Bold, fontSize = 20.sp) // Username part
        Text(email, color = Color.Gray)
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = { /* Edit Profile */ },
        ) {
            Text("Edit Profile")
        }

        Spacer(Modifier.height(24.dp))
        Text("Bookmarks", fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))
        Spacer(Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(16.dp)) {
            items(favGames) { game ->
                BookmarkCard(game, ctx, Modifier.animateItem(TweenSpec())) {
                    favGames.remove(game)
                }
            }
        }
    }
}


@Composable
fun BookmarkCard(game: Game, ctx: Context, modifier: Modifier = Modifier, onDelete: () -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(game.title, fontWeight = FontWeight.Bold)
                Text(game.console, style = MaterialTheme.typography.bodyMedium)
                Text("${game.price} $", fontWeight = FontWeight.Medium)
            }
            // Remove bookmark in DB and update UI list
            IconButton({
                MyDatabase.getInstance(ctx).gameDAO().delete(game)
                onDelete()
            }) {
                Icon(
                    painterResource(R.drawable.ic_cart_delete),
                    contentDescription = "Bookmarked",
                    tint = RedPrimary
                )
            }
        }
    }
}


@Preview
@Composable
fun ProfileScreenPreview() {
    GamerAppTheme(dynamicColor = false) {
        ProfileScreen()
    }
}