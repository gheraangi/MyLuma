package id.antasari.myluma_230104040121

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import id.antasari.myluma_230104040121.data.MyLumaDatabase
import id.antasari.myluma_230104040121.data.UserPrefsRepository
import id.antasari.myluma_230104040121.ui.components.BottomNavBar
import id.antasari.myluma_230104040121.ui.navigation.AppNavHost
import id.antasari.myluma_230104040121.ui.navigation.Routes
import id.antasari.myluma_230104040121.ui.theme.MyLumaTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = MyLumaDatabase.getInstance(applicationContext)
        val prefs = UserPrefsRepository(applicationContext)

        setContent {
            MyLumaTheme {

                val navController = rememberNavController()
                val scope = rememberCoroutineScope()

                val onboardingCompleted by prefs.onboardingCompletedFlow.collectAsState(initial = false)
                val userName by prefs.userNameFlow.collectAsState(initial = null)

                val startDestination =
                    if (onboardingCompleted) Routes.HOME else Routes.ONBOARD_WELCOME

                Scaffold(
                    bottomBar = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(70.dp)
                        ) {

                            BottomNavBar(
                                navController = navController,
                                currentRoute = navController.currentBackStackEntry?.destination?.route
                            )

                            FloatingActionButton(
                                onClick = { navController.navigate(Routes.NEW_ENTRY) },
                                containerColor = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .align(Alignment.TopCenter)
                                    .offset(y = (-20).dp)
                            ) {
                                Text("+")
                            }
                        }
                    }
                ) { paddingValues ->

                    AppNavHost(
                        navController = navController,
                        startDestination = startDestination,
                        onSaveUserName = { name ->
                            scope.launch { prefs.saveUserName(name) }
                        },
                        onSetOnboardingCompleted = {
                            scope.launch { prefs.setOnboardingCompleted(true) }
                        },
                        userName = userName,
                        paddingValues = PaddingValues(
                            bottom = paddingValues.calculateBottomPadding()
                        )
                    )
                }
            }
        }
    }
}
