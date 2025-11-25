package id.antasari.myluma_230104040121.ui.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myluma_230104040121.data.DiaryRepository
import id.antasari.myluma_230104040121.data.MyLumaDatabase
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.*

@Composable
fun CalendarScreen(navController: NavController) {
    val context = LocalContext.current
    val repo = remember { DiaryRepository(MyLumaDatabase.getInstance(context).diaryDao()) }

    val entries by repo.entriesFlow().collectAsState(initial = emptyList())

    var currentMonth by remember { mutableStateOf(YearMonth.now()) }
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }

    val grouped = entries.groupBy {
        LocalDate.ofEpochDay(it.timestamp / 86400000)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        // 🔹 Month header + navigation
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { currentMonth = currentMonth.minusMonths(1) }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Prev")
            }

            Text(
                currentMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault()),
                style = MaterialTheme.typography.headlineMedium
            )

            IconButton(onClick = { currentMonth = currentMonth.plusMonths(1) }) {
                Icon(Icons.Default.ArrowForward, contentDescription = "Next")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 🔹 Calendar grid
        CalendarGrid(
            currentMonth = currentMonth,
            selectedDate = selectedDate,
            onSelect = { selectedDate = it },
            markedDates = grouped.keys.toSet()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Journal list for selected date
        val todayEntries = grouped[selectedDate].orEmpty()

        if (todayEntries.isEmpty()) {
            Text("No entries", style = MaterialTheme.typography.bodyMedium)
        } else {
            todayEntries.forEach { e ->
                ListItem(
                    headlineContent = { Text(e.title) },
                    supportingContent = { Text(e.content.take(120)) },
                    modifier = Modifier.clickable {
                        navController.navigate("detail/${e.id}")
                    }
                )
                Divider()
            }
        }
    }
}

@Composable
fun CalendarGrid(
    currentMonth: YearMonth,
    selectedDate: LocalDate,
    onSelect: (LocalDate) -> Unit,
    markedDates: Set<LocalDate>
) {
    val firstDay = currentMonth.atDay(1)
    val firstDayOfWeek = firstDay.dayOfWeek.value % 7
    val totalDays = currentMonth.lengthOfMonth()

    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf("Sun","Mon","Tue","Wed","Thu","Fri","Sat").forEach {
                Text(it, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
            }
        }

        var dayCounter = 1 - firstDayOfWeek

        repeat(6) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                repeat(7) {
                    val date = if (dayCounter in 1..totalDays)
                        currentMonth.atDay(dayCounter)
                    else null

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(4.dp)
                            .aspectRatio(1f)
                            .clickable(enabled = date != null) {
                                date?.let { onSelect(it) }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        date?.let {
                            val hasEntry = markedDates.contains(it)
                            val isSelected = it == selectedDate

                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(
                                        when {
                                            isSelected -> MaterialTheme.colorScheme.primary
                                            hasEntry -> Color(0xFFB39DDB)
                                            else -> Color.Transparent
                                        },
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    it.dayOfMonth.toString(),
                                    color = if (isSelected) Color.White else Color.Black
                                )
                            }
                        }
                    }

                    dayCounter++
                }
            }
        }
    }
}
