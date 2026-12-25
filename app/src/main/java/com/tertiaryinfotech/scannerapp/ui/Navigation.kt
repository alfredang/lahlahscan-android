package com.tertiaryinfotech.scannerapp.ui

import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tertiaryinfotech.scannerapp.vm.ScannerViewModel

object Routes {
    const val HOME = "home"
    const val PREVIEW = "preview"
    const val FILTER = "filter/{pageId}"
    const val EXPORT = "export"
    const val FILES = "files"
    const val DETAIL = "detail/{docId}"
    const val FEEDBACK = "feedback"
    const val SETTINGS = "settings"

    fun filter(pageId: String) = "filter/$pageId"
    fun detail(docId: String) = "detail/$docId"
}

private data class TabItem(val route: String, val label: String, val icon: ImageVector)

private val tabs = listOf(
    TabItem(Routes.HOME, "Scan", Icons.Filled.DocumentScanner),
    TabItem(Routes.FILES, "Files", Icons.Filled.Folder),
    TabItem(Routes.FEEDBACK, "Feedback", Icons.Filled.Forum),
    TabItem(Routes.SETTINGS, "Settings", Icons.Filled.Settings)
)

@Composable
fun AppNav() {
    val navController = rememberNavController()
    // Share one ScannerViewModel across the whole capture/edit flow by scoping it to the Activity.
    val activity = LocalContext.current as ComponentActivity
    val scannerVm: ScannerViewModel = viewModel(
        viewModelStoreOwner = activity,
        factory = ScannerViewModel.Factory
    )
    val entry by navController.currentBackStackEntryAsState()
    val route = entry?.destination?.route

    Scaffold(
        // Each screen has its own Scaffold, which handles the status bar.
        contentWindowInsets = WindowInsets(0.dp),
        bottomBar = {
            // Hidden while editing a scan or reading a document.
            if (tabs.any { it.route == route }) BottomBar(route) { navController.openTab(it) }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(padding).consumeWindowInsets(padding)
        ) {
            composable(Routes.HOME) { HomeScreen(navController, scannerVm) }
            composable(Routes.PREVIEW) { PreviewScreen(navController, scannerVm) }
            composable(Routes.FILTER) { backStack ->
                val pageId = backStack.arguments?.getString("pageId").orEmpty()
                FilterScreen(navController, scannerVm, pageId)
            }
            composable(Routes.EXPORT) { ExportScreen(navController, scannerVm) }
            composable(Routes.FILES) { LibraryScreen(navController) }
            composable(Routes.DETAIL) { backStack ->
                val docId = backStack.arguments?.getString("docId").orEmpty()
                DocumentDetailScreen(navController, docId)
            }
            composable(Routes.FEEDBACK) { FeedbackScreen() }
            composable(Routes.SETTINGS) { SettingsScreen() }
        }
    }
}

@Composable
private fun BottomBar(route: String?, onSelect: (String) -> Unit) {
    val accent = MaterialTheme.colorScheme.primary
    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainer) {
        tabs.forEach { tab ->
            NavigationBarItem(
                selected = tab.route == route,
                onClick = { onSelect(tab.route) },
                icon = { Icon(tab.icon, contentDescription = null) },
                label = { Text(tab.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = accent,
                    selectedTextColor = accent,
                    indicatorColor = accent.copy(alpha = 0.14f)
                )
            )
        }
    }
}

/** Switch tab, keeping each tab's own state and always leaving Scan as the first screen. */
fun NavHostController.openTab(route: String) {
    navigate(route) {
        popUpTo(Routes.HOME) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

/** Pop the whole editor flow back to Home. */
fun NavHostController.backToHome() {
    popBackStack(Routes.HOME, inclusive = false)
}
