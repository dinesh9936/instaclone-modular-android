package com.ramasofts.instaclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.ramasofts.core_ui.theme.InstaTheme
import com.ramasofts.feature_auth.navigation.AUTH_ROUTE
import com.ramasofts.feature_auth.navigation.authGraph
import com.ramasofts.feature_feed.navigation.FEED_ROUTE
import com.ramasofts.feature_feed.navigation.feedGraph
import com.ramasofts.feature_profile.navigation.PROFILE_ROUTE
import com.ramasofts.feature_profile.navigation.profileGraph
import com.ramasofts.feature_upload.navigation.UPLOAD_ROUTE
import com.ramasofts.feature_upload.navigation.uploadGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InstaTheme {
                AppEntry()
            }
        }
    }
}

@Composable
fun AppEntry() {
    val navController = rememberNavController()
    Scaffold(
        topBar = { /* optional global topbar */ },
        bottomBar = { AppBottomBar(navController) }
    ) { innerPadding ->
        AppNavHost(navController = navController, modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun AppBottomBar(navController: NavHostController) {
    val items = listOf(
        BottomNavItem("Feed", FEED_ROUTE, Icons.Default.Home),
        BottomNavItem("Upload", UPLOAD_ROUTE, Icons.Default.Add),
        BottomNavItem("Profile", PROFILE_ROUTE, Icons.Default.Person)
    )

    NavigationBar {
        // use currentBackStackEntryAsState if you want active highlighting
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = false, // optional: compute from navController.currentBackStackEntry
                onClick = { navController.navigate(item.route) {
                    // avoid multiple copies
                    launchSingleTop = true
                    restoreState = true
                } }
            )
        }
    }
}

data class BottomNavItem(val label: String, val route: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = AUTH_ROUTE, modifier = modifier) {
        // authGraph requires onSuccess to navigate to feed
        authGraph(navController = navController) {
            navController.navigate(FEED_ROUTE) {
                popUpTo(AUTH_ROUTE) { inclusive = true }
            }
        }

        // feedGraph (no args)
        feedGraph()

        // uploadGraph (we pass onUploaded to navigate back to feed)
        uploadGraph(onUploaded = {
            navController.navigate(FEED_ROUTE) {
                launchSingleTop = true
            }
        })

        // profileGraph
        profileGraph()
    }
}
