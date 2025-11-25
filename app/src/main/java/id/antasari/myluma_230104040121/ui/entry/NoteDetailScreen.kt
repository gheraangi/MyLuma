package id.antasari.myluma_230104040121.ui.entry

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myluma_230104040121.data.DiaryRepository
import id.antasari.myluma_230104040121.data.MyLumaDatabase
import id.antasari.myluma_230104040121.ui.components.DateFormatter
import kotlinx.coroutines.launch
import id.antasari.myluma_230104040121.ui.navigation.Routes
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun NoteDetailScreen(navController: NavController, entryId: Long) {
    val context = LocalContext.current
    val repo = remember { DiaryRepository(MyLumaDatabase.getInstance(context).diaryDao()) }
    val scope = rememberCoroutineScope()

    var entry by remember { mutableStateOf<id.antasari.myluma_230104040121.data.DiaryEntry?>(null) }

    LaunchedEffect(entryId) {
        entry = repo.getById(entryId)
    }

    val moodEmoji = mapOf(
        "Happy" to "😊",
        "Sad" to "😢",
        "Angry" to "😡",
        "Love" to "😍",
        "Tired" to "🥱",
        "Stress" to "😣",
        "Excited" to "🤩"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // TOP BAR
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                DateFormatter.format(entry?.timestamp ?: System.currentTimeMillis()),
                style = MaterialTheme.typography.labelMedium
            )

            Row {
                TextButton(onClick = { navController.navigate("edit/$entryId") }) {
                    Text("Edit")
                }
                TextButton(onClick = {
                    scope.launch {
                        entry?.let {
                            repo.delete(it)
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.HOME) { inclusive = false }
                            }
                        }
                    }
                }) {
                    Text("Delete")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // TITLE
        Text(
            entry?.title ?: "",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        // CONTENT CARD
        Card(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    entry?.content ?: "",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // MOOD ROW
        Text(
            "Mood: ${moodEmoji[entry?.mood] ?: ""} ${entry?.mood ?: ""}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
