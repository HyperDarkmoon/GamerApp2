package tn.esprit.gamerapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tn.esprit.gamerapp.R
import tn.esprit.gamerapp.models.News
import tn.esprit.gamerapp.ui.theme.GamerAppTheme
import tn.esprit.gamerapp.ui.theme.RedPrimary

@Composable
fun NewsScreen() {

    val newsList = listOf(
        News("Top 10 Gaming News of the Day", "Here's the latest news from the gaming and e-sports world.", R.drawable.top_10),
        News("The Legend of Zelda", "Tears of the Kingdom expansion details released!", R.drawable.zelda),
        News("Top 10 Gaming News of the Day", "Here's the latest news from the gaming and e-sports world.", R.drawable.top_10),
        News("The Legend of Zelda", "Tears of the Kingdom expansion details released!", R.drawable.zelda),
        News("Top 10 Gaming News of the Day", "Here's the latest news from the gaming and e-sports world.", R.drawable.top_10),
        News("The Legend of Zelda", "Tears of the Kingdom expansion details released!", R.drawable.zelda),
        News("Top 10 Gaming News of the Day", "Here's the latest news from the gaming and e-sports world.", R.drawable.top_10),
        News("The Legend of Zelda", "Tears of the Kingdom expansion details released!", R.drawable.zelda),
    )


    LazyColumn(
/**
 * Displays a scrollable list of curated news items.
 *
 * Uses [LazyColumn] to efficiently compose only the visible news cards.
 */
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {

        items(newsList) { news ->
            NewsCard(news)
        }
    }
}


@Composable
fun NewsCard(news: News) {
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Image(
                painter = painterResource(id = news.imageRes),
                contentDescription = news.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Crop
            )
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(news.title, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(news.description, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(6.dp))
                TextButton(
                    onClick = { /* TODO */ },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Show More", color = RedPrimary, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Preview
@Composable
fun NewsScreenPreview() {
    GamerAppTheme(dynamicColor = false) {
        NewsScreen()
    }
}

