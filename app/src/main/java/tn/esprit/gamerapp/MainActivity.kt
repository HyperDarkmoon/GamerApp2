package tn.esprit.gamerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import tn.esprit.gamerapp.screens.ForgotPasswordScreen
import tn.esprit.gamerapp.screens.LoginScreen
import tn.esprit.gamerapp.screens.NewsScreen
import tn.esprit.gamerapp.screens.ProfileScreen
import tn.esprit.gamerapp.screens.RegisterScreen
import tn.esprit.gamerapp.screens.ResetPasswordScreen
import tn.esprit.gamerapp.screens.SplashScreen
import tn.esprit.gamerapp.screens.StoreScreen
import tn.esprit.gamerapp.screens.VerifyCodeScreen
import tn.esprit.gamerapp.ui.theme.GamerAppTheme
import tn.esprit.gamerapp.utils.CustomBottomNavigationBar
import tn.esprit.gamerapp.utils.CustomTopAppBar
import tn.esprit.gamerapp.utils.getEmail

/**
 * Root activity hosting the app's Jetpack Compose UI and navigation graph.
 *
 * Key responsibilities:
 * - Set up Material3 theme and the Scaffold layout (top bar, bottom navigation, snackbar host).
 * - Initialize a NavController and define the navigation graph with routes and arguments.
 * - Dynamically show/hide top/bottom bars and cart icon based on the current destination.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Draw content edge-to-edge under system bars for modern look
        setContent {
            GamerAppTheme(dynamicColor = false) { // App-wide color palette/typography
                val snackbarHostState = remember { SnackbarHostState() } // Snackbar controller to enqueue messages
                val navController = rememberNavController() // Controller driving navigation between composables
                var showBottomBar by remember { mutableStateOf(false) } // Toggle bottom nav visibility
                var showTopBar by remember { mutableStateOf(false) } // Toggle top app bar visibility
                var showCartIcon by remember { mutableStateOf(false) } // Toggle cart action icon visibility
                var title by remember { mutableStateOf("News") } // Top bar title bound to current page
                // Decide which screen to start from based on persisted user email
                val startingRoute = if (getEmail(LocalContext.current).isEmpty()) "login" else "news"
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        // Bottom navigation is provided only on main tabs
                        if (showBottomBar)
                            CustomBottomNavigationBar(navController = navController) { text ->
                                title = text // Update page title when tab changes
                            }
                    },
                    topBar = {
                        // Top app bar appears on main tabs; cart icon only on Store
                        if (showTopBar)
                            CustomTopAppBar(showCartIcon, title)
                    },
                    snackbarHost = {
                        SnackbarHost(snackbarHostState) // Hosts transient feedback messages
                    }) { innerPadding ->
                    // Navigation graph: define all composable destinations
                    NavHost(navController = navController, startDestination = "splash", modifier = Modifier.padding(innerPadding)) {
                        composable("splash") {
                            // Splash: no bars/icons shown
                            showBottomBar = false
                            showTopBar = false
                            showCartIcon = false
                            SplashScreen(onTimeout = {
                                navController.navigate(startingRoute) {
                                    popUpTo("splash") { inclusive = true }
                                }
                            })
                        }
                        composable("register") {
                            // Auth flows: hide app bars
                            showBottomBar = false
                            showTopBar = false
                            showCartIcon = false
                            RegisterScreen(navController, snackbarHostState)
                        }
                        composable("forgot-password") {
                            showBottomBar = false
                            showTopBar = false
                            showCartIcon = false
                            ForgotPasswordScreen(navController, snackbarHostState)
                        }
                        composable("verify-code/{code}", arguments = listOf(navArgument("code") {
                            type = NavType.StringType
                        })) { entry ->
                            // Read path argument with a default value
                            val code = entry.arguments!!.getString("code", "")
                            showBottomBar = false
                            showTopBar = false
                            showCartIcon = false
                            VerifyCodeScreen(navController, code, snackbarHostState)
                        }
                        composable("reset-password") {
                            showBottomBar = false
                            showTopBar = false
                            showCartIcon = false
                            ResetPasswordScreen(navController, snackbarHostState)
                        }
                        composable("login") {
                            showBottomBar = false
                            showCartIcon = false
                            showTopBar = false
                            LoginScreen(navController, snackbarHostState)
                        }
                        composable("news") {
                            showBottomBar = true
                            showTopBar = true
                            showCartIcon = false
                            NewsScreen()
                        }
                        composable("store") {
                            showBottomBar = true
                            showTopBar = true
                            showCartIcon = true
                            StoreScreen(snackbarHostState)
                        }
                        composable("profile") {
                            showBottomBar = true
                            showTopBar = true
                            showCartIcon = false
                            ProfileScreen()
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GamerAppTheme(dynamicColor = false) {
        CustomTopAppBar(showCartIcon = true, "GamerApp") // Design-time preview of the top app bar
    }
}