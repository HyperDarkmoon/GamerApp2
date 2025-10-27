package tn.esprit.gamerapp.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import tn.esprit.gamerapp.R
import tn.esprit.gamerapp.ui.theme.GamerAppTheme

/**
 * Simple splash screen that delays for a fixed time then calls [onTimeout].
 *
 * Uses [LaunchedEffect] to run a suspend function in composition scope.
 */
@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(true) {
        delay(3000) // Simulate loading
        onTimeout() // Navigate away after the delay
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.gamer_logo),
            contentDescription = "App Logo",
            modifier = Modifier.size(160.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    GamerAppTheme(dynamicColor = false) {
        SplashScreen() {}
    }
}