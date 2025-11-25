package id.antasari.myluma_230104040121.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myluma_230104040121.R
import id.antasari.myluma_230104040121.data.DiaryRepository
import id.antasari.myluma_230104040121.data.MyLumaDatabase
import id.antasari.myluma_230104040121.ui.components.DateFormatter
import id.antasari.myluma_230104040121.ui.navigation.Routes
import kotlinx.coroutines.flow.collectLatest
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import id.antasari.myluma_230104040121.ui.components.moodEmoji

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val repo = remember { DiaryRepository(MyLumaDatabase.getInstance(context).diaryDao()) }

    val entries by produceState(
        initialValue = emptyList<id.antasari.myluma_230104040121.data.DiaryEntry>(),
        key1 = repo
    ) {
        repo.entriesFlow().collect { value = it }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Routes.NEW_ENTRY) },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Text("+")
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            // Banner top
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .padding(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.banner_diary),
                    contentDescription = "Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                        .clip(RoundedCornerShape(16.dp))
                )
            }
            var search by remember { mutableStateOf("") }

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Search your journal...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp)
            ) {
                val filtered = entries.filter {
                    it.title.contains(search, ignoreCase = true) ||
                            it.content.contains(search, ignoreCase = true)
                }
                items(entries) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable { navController.navigate("detail/${entry.id}") },
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFECE4F5)
                        ),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.width(60.dp)
                            ) {
                                Text(
                                    DateFormatter.dayNumber(entry.timestamp),
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    DateFormatter.monthName(entry.timestamp),
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    entry.title,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    entry.content,
                                    maxLines = 2,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            Text(
                                "${moodEmoji(entry.mood)} ${entry.mood}",
                                style = MaterialTheme.typography.bodySmall
                            )

                        }
                    }
                }

            }

        }
    }
}
