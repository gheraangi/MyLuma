package id.antasari.myluma_230104040121.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.myluma_230104040121.ui.calendar.CalendarScreen
import id.antasari.myluma_230104040121.ui.entry.EditEntryScreen
import id.antasari.myluma_230104040121.ui.entry.NewEntryScreen
import id.antasari.myluma_230104040121.ui.entry.NoteDetailScreen
import id.antasari.myluma_230104040121.ui.home.HomeScreen
import id.antasari.myluma_230104040121.ui.insights.InsightsScreen
import id.antasari.myluma_230104040121.ui.onboarding.OnboardingScreens
import id.antasari.myluma_230104040121.ui.settings.SettingsScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: String,
    onSaveUserName: (String) -> Unit,
    onSetOnboardingCompleted: () -> Unit,
    userName: String?,
    paddingValues: PaddingValues
) {
    NavHost(navController = navController, startDestination = startDestination) {
        // Onboarding flow
        composable(Routes.ONBOARD_WELCOME) {
            OnboardingScreens.Welcome(navController)
        }
        composable(Routes.ONBOARD_NAME) {
            OnboardingScreens.AskName(navController, onSaveUserName)
        }
        composable(Routes.ONBOARD_HELLO) {
            OnboardingScreens.Hello(navController, userName ?: "")
        }
        composable(Routes.ONBOARD_DONE) {
            OnboardingScreens.Done(navController, onSetOnboardingCompleted)
        }

        // Main tabs
        composable(Routes.HOME) {
            HomeScreen(navController)
        }
        composable(Routes.CALENDAR) {
            CalendarScreen(navController)
        }
        composable(Routes.INSIGHTS) {
            InsightsScreen()
        }
        composable(Routes.SETTINGS) {
            SettingsScreen()
        }

        // Entry flows
        composable(Routes.NEW_ENTRY) {
            NewEntryScreen(navController)
        }
        composable("detail/{entryId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("entryId")?.toLongOrNull() ?: 0L
            NoteDetailScreen(navController, entryId = id)
        }
        composable("edit/{entryId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("entryId")?.toLongOrNull() ?: 0L
            EditEntryScreen(navController, entryId = id)
        }
    }
}