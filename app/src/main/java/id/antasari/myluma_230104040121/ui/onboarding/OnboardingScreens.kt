package id.antasari.myluma_230104040121.ui.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myluma_230104040121.ui.navigation.Routes
import id.antasari.myluma_230104040121.ui.theme.PastelLavender

object OnboardingScreens {

    @Composable
    fun Welcome(navController: NavController) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Spacer(modifier = Modifier.height(12.dp))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Welcome to My Luma!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Your gentle space to write and reflect.", style = MaterialTheme.typography.bodyMedium)
                }

                // simple illustration placeholder (use drawable/banner_diary.jpg if added)
                Box(
                    modifier = Modifier
                        .height(200.dp)
                        .fillMaxWidth()
                        .background(PastelLavender.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🌸", style = MaterialTheme.typography.displaySmall)
                }

                Button(onClick = { navController.navigate(Routes.ONBOARD_NAME) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Get Started")
                }
            }
        }
    }

    @Composable
    fun AskName(navController: NavController, onSaveUserName: (String) -> Unit) {
        var name by remember { mutableStateOf("") }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("What's your name?", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(value = name, onValueChange = { name = it }, placeholder = { Text("Your name") }, modifier = Modifier.fillMaxWidth())
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                TextButton(onClick = { navController.navigate(Routes.ONBOARD_HELLO) }) {
                    Text("Skip")
                }
                Button(onClick = {
                    if (name.isNotBlank()) {
                        onSaveUserName(name)
                        navController.navigate(Routes.ONBOARD_HELLO)
                    }
                }) {
                    Text("Confirm")
                }
            }
        }
    }

    @Composable
    fun Hello(navController: NavController, name: String) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Welcome to your My Luma,\n$name!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Simpan jejak waktu fana", style = MaterialTheme.typography.titleMedium)
                        Text("Cermin sunyi — catat momen singkatmu.", style = MaterialTheme.typography.bodySmall)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Privasi & Ketentraman")
                        Text("Catatan tersimpan hanya di perangkatmu.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Button(onClick = { navController.navigate(Routes.ONBOARD_DONE) }, modifier = Modifier.fillMaxWidth()) {
                Text("Next")
            }
        }
    }

    @Composable
    fun Done(navController: NavController, onSetOnboardingCompleted: () -> Unit) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("You're all set!", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Mulai menulis dan menjadi saksi atas dirimu.")
            }

            Button(onClick = {
                onSetOnboardingCompleted()
                navController.navigate(Routes.HOME) {
                    popUpTo(Routes.ONBOARD_WELCOME) { inclusive = true }
                }
            }, modifier = Modifier.fillMaxWidth()) {
                Text("Open My Luma")
            }
        }
    }
}
