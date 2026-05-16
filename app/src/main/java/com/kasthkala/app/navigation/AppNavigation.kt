package com.kasthkala.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.kasthkala.app.data.local.AppDatabase
import com.kasthkala.app.data.repository.PortfolioRepository
import com.kasthkala.app.data.repository.QuoteRepository
import com.kasthkala.app.ui.catalog.CatalogScreen
import com.kasthkala.app.ui.catalog.DesignDetailScreen
import com.kasthkala.app.ui.estimator.EstimatorScreen
import com.kasthkala.app.ui.portfolio.PortfolioScreen
import com.kasthkala.app.ui.quote.QuoteScreen
import com.kasthkala.app.ui.quote.SavedQuotesScreen

sealed class Screen(val route: String, val titleEn: String, val titleKn: String, val icon: ImageVector) {
    object Catalog   : Screen("catalog",   "Catalog",   "ಕ್ಯಾಟಲಾಗ್",    Icons.Filled.AutoAwesome)
    object Estimator : Screen("estimator", "Estimator", "ಅಂದಾಜು",         Icons.Filled.Calculate)
    object Quote     : Screen("quote",     "Quote",     "ಉದ್ಧರಣ",          Icons.Filled.RequestQuote)
    object Portfolio : Screen("portfolio", "Portfolio", "ಪೋರ್ಟ್‌ಫೋಲಿಯೊ",  Icons.Filled.Collections)
}

val bottomNavItems = listOf(Screen.Catalog, Screen.Estimator, Screen.Quote, Screen.Portfolio)

@Composable
fun AppNavigation(useKannada: Boolean) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val db = remember { AppDatabase.getInstance(context) }
    val quoteRepo = remember { QuoteRepository(db.quoteDao()) }
    val portfolioRepo = remember { PortfolioRepository(db.portfolioDao()) }

    // shared estimator result passed between screens
    var sharedMaterialCost by remember { mutableFloatStateOf(0f) }
    var sharedDesignName   by remember { mutableStateOf("") }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = bottomNavItems.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = androidx.compose.ui.graphics.Color(0xFF1E1E1E)
                ) {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon  = { Icon(screen.icon, contentDescription = null) },
                            label = { Text(if (useKannada) screen.titleKn else screen.titleEn,
                                style = MaterialTheme.typography.labelSmall) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor   = MaterialTheme.colorScheme.primary,
                                selectedTextColor   = MaterialTheme.colorScheme.primary,
                                indicatorColor      = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController    = navController,
            startDestination = Screen.Catalog.route,
            modifier         = androidx.compose.ui.Modifier
        ) {
            composable(Screen.Catalog.route) {
                CatalogScreen(
                    useKannada       = useKannada,
                    innerPadding     = innerPadding,
                    onDesignClick    = { id -> navController.navigate("design_detail/$id") },
                    onEstimateClick  = { id ->
                        sharedDesignName = id
                        navController.navigate(Screen.Estimator.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable("design_detail/{designId}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("designId")?.toIntOrNull() ?: return@composable
                DesignDetailScreen(
                    designId     = id,
                    useKannada   = useKannada,
                    onBack       = { navController.popBackStack() },
                    onEstimate   = { dName ->
                        sharedDesignName = dName
                        navController.navigate(Screen.Estimator.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        }
                    }
                )
            }
            composable(Screen.Estimator.route) {
                EstimatorScreen(
                    useKannada       = useKannada,
                    innerPadding     = innerPadding,
                    prefilledName    = sharedDesignName,
                    onAddToQuote     = { cost, name ->
                        sharedMaterialCost = cost
                        sharedDesignName = name
                        navController.navigate(Screen.Quote.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(Screen.Quote.route) {
                QuoteScreen(
                    useKannada       = useKannada,
                    innerPadding     = innerPadding,
                    prefilledMaterial = sharedMaterialCost,
                    prefilledDesign  = sharedDesignName,
                    repository       = quoteRepo,
                    onViewSaved      = { navController.navigate("saved_quotes") }
                )
            }
            composable("saved_quotes") {
                SavedQuotesScreen(
                    useKannada  = useKannada,
                    repository  = quoteRepo,
                    onBack      = { navController.popBackStack() }
                )
            }
            composable(Screen.Portfolio.route) {
                PortfolioScreen(
                    useKannada  = useKannada,
                    innerPadding = innerPadding,
                    repository  = portfolioRepo
                )
            }
        }
    }
}
