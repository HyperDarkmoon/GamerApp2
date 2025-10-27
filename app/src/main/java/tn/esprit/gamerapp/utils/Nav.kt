package tn.esprit.gamerapp.utils


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import tn.esprit.gamerapp.R
import tn.esprit.gamerapp.ui.theme.RedPrimary


/** Simple model describing an item in the bottom navigation bar. */
class MyNavItem(val icon: ImageVector, val title: String, val route: String)

/** Static list of tab items for the bottom navigation. */
val bottomNavigationItems = listOf(
    MyNavItem(Icons.Outlined.Home, "News", "news"),
    MyNavItem(Icons.Outlined.ShoppingCart, "Store", "store"),
    MyNavItem(Icons.Outlined.AccountCircle, "Profile", "profile")
)

/**
 * Bottom navigation bar that syncs with the current destination and navigates on item click.
 *
 * - Uses [currentBackStackEntryAsState] to recompute selection when route changes.
 * - Calls [onPageChange] to update title in the top app bar.
 */
@Composable
fun CustomBottomNavigationBar(navController: NavHostController, onPageChange: (text: String) -> Unit) {

    val currentDestination = navController.currentBackStackEntryAsState().value?.destination

    NavigationBar(containerColor = RedPrimary) {
        bottomNavigationItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = currentDestination?.route == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                        onPageChange(item.title)
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = Color.Black,
                    selectedTextColor = Color.White,
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopAppBar(showCartIcon: Boolean, title: String) {

    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = RedPrimary,
        ),
        title = { Text(title, color = Color.White) },
        actions = {
            Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White) // Placeholder action
            if (showCartIcon) {
                IconButton(onClick = { /* Handle cart icon click */ }) {
                    Icon(painterResource(R.drawable.ic_cart_checkout), contentDescription = "Cart", tint = Color.White)
                }
            }
        }
    )

}