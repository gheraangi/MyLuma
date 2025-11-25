package id.antasari.myluma_230104040121.ui.insights

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun InsightsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Insights", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        // --- STATS ROW ---
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            InsightStatCard("6", "Entries")
            InsightStatCard("6", "Moods")
            InsightStatCard("6", "Streak")
        }

        Spacer(Modifier.height(16.dp))

        // --- STREAK CARD ---
        StreakCard()

        Spacer(Modifier.height(16.dp))

        // --- TEMPLATE SUGGESTION ---
        TemplateCard()

        Spacer(Modifier.height(16.dp))

        // --- TRENDS ---
        TrendsCard()
    }
}

@Composable
fun InsightStatCard(value: String, label: String) {
    Column(
        modifier = Modifier
            .width(120.dp)
            .height(90.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF5F3FF))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(value, style = MaterialTheme.typography.headlineSmall)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun StreakCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF5F3FF))
            .padding(16.dp)
    ) {
        Text("Diary Streak", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        Row {
            repeat(7) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF7E57C2)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("✓", color = Color.White)
                }
                Spacer(Modifier.width(6.dp))
            }
        }

        Spacer(Modifier.height(8.dp))
        Text("🔥 Longest chain: 6", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun TemplateCard() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF5F3FF))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("No ideas to write about?", style = MaterialTheme.typography.titleMedium)
            Text("Try out the writing templates!")
        }
        Button(onClick = {}, shape = RoundedCornerShape(12.dp)) {
            Text("Try it")
        }
    }
}

@Composable
fun TrendsCard() {
    val moodColors = listOf(
        Color(0xFF7E57C2), // Happy
        Color(0xFF42A5F5), // Cool
        Color(0xFFE57373), // Angry
        Color(0xFF64B5F6), // Sad
        Color(0xFFFFB74D), // Tired
        Color(0xFF81C784), // Calm
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF5F3FF))
            .padding(16.dp)
    ) {
        Text("Trends", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            // --- DONUT CHART ---
            Canvas(modifier = Modifier.size(120.dp)) {
                var startAngle = -90f
                val sweepAngle = 360f / moodColors.size

                moodColors.forEach { c ->
                    drawArc(
                        color = c,
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        style = Stroke(width = 22f)
                    )
                    startAngle += sweepAngle
                }
            }

            Spacer(Modifier.width(16.dp))

            Column {
                listOf("Happy", "Cool", "Angry", "Sad", "Tired", "Calm").forEach {
                    Text("$it — 17%")
                }
            }
        }
    }
}
