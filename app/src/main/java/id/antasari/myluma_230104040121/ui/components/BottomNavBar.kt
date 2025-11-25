package id.antasari.myluma_230104040121.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myluma_230104040121.ui.navigation.Routes

@Composable
fun BottomNavBar(navController: NavController, currentRoute: String?) {

    NavigationBar(
        tonalElevation = 4.dp
    ) {

        NavigationBarItem(
            selected = currentRoute == Routes.HOME,
            onClick = { navController.navigate(Routes.HOME) { launchSingleTop = true } },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.CALENDAR,
            onClick = { navController.navigate(Routes.CALENDAR) { launchSingleTop = true } },
            icon = { Icon(Icons.Filled.DateRange, contentDescription = "Calendar") },
            label = { Text("Calendar") }
        )

        // 👇 ruang kosong untuk FAB seperti Minda
        Spacer(modifier = Modifier.width(48.dp))

        NavigationBarItem(
            selected = currentRoute == Routes.INSIGHTS,
            onClick = { navController.navigate(Routes.INSIGHTS) { launchSingleTop = true } },
            icon = { Icon(Icons.Filled.List, contentDescription = "Insights") },
            label = { Text("Insights") }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.SETTINGS,
            onClick = { navController.navigate(Routes.SETTINGS) { launchSingleTop = true } },
            icon = { Icon(Icons.Filled.Settings, contentDescription = "Settings") },
            label = { Text("Settings") }
        )
    }
}
