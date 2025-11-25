package id.antasari.myluma_230104040121.ui.entry

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myluma_230104040121.data.DiaryRepository
import id.antasari.myluma_230104040121.data.MyLumaDatabase
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EditEntryScreen(navController: NavController, entryId: Long) {
    val context = LocalContext.current
    val repo = remember { DiaryRepository(MyLumaDatabase.getInstance(context).diaryDao()) }
    val scope = rememberCoroutineScope()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    val moods = listOf(
        "Happy" to "😊",
        "Sad" to "😢",
        "Angry" to "😡",
        "Love" to "😍",
        "Tired" to "🥱",
        "Stress" to "😣",
        "Excited" to "🤩"
    )

    var selectedMood by remember { mutableStateOf("Happy") }

    LaunchedEffect(entryId) {
        val entry = repo.getById(entryId)
        entry?.let {
            title = it.title
            content = it.content
            selectedMood = it.mood
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Edit entry", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Content") },
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            moods.forEach { (text, emoji) ->
                FilterChip(
                    selected = selectedMood == text,
                    onClick = { selectedMood = text },
                    label = { Text("$emoji $text") }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(onClick = { navController.popBackStack() }) {
                Text("Cancel")
            }

            Button(
                onClick = {
                    scope.launch {
                        val e = repo.getById(entryId)
                        if (e != null) {
                            repo.update(
                                e.copy(
                                    title = title,
                                    content = content,
                                    mood = selectedMood
                                )
                            )
                            navController.popBackStack()
                            navController.navigate("detail/$entryId")
                        }
                    }
                }
            ) {
                Text("Save")
            }
        }
    }
}
