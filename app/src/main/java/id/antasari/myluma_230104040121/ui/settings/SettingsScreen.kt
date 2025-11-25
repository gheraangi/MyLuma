package id.antasari.myluma_230104040121.ui.settings

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import id.antasari.myluma_230104040121.R

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // -------------------------
        // Avatar + Title
        // -------------------------
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {

            // Avatar kecil
            Image(
                painter = painterResource(id = R.drawable.default_avatar),
                contentDescription = "Avatar",
                modifier = Modifier
                    .size(45.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFECE3FF))
                    .padding(6.dp)
            )

            Spacer(Modifier.width(12.dp))
            Text("Settings", style = MaterialTheme.typography.headlineMedium)
        }


        // -------------------------
        // Section 1: Security
        //-------------------------
        SettingsItem(icon = Icons.Default.Lock, title = "Password (PIN)")
        SettingsItem(icon = Icons.Default.Create, title = "Themes")

        SectionLabel("MY DATA")
        SettingsItem(icon = Icons.Default.Build, title = "Backup & Restore")
        SettingsItem(icon = Icons.Default.Delete, title = "Delete app data")

        SectionLabel("REMINDERS")
        SettingsItem(icon = Icons.Default.Notifications, title = "Daily logging reminder")

        SectionLabel("OTHER")
        SettingsItem(icon = Icons.Default.Share, title = "Share with friends")
        SettingsItem(icon = Icons.Default.Call, title = "Help and Feedback")
        SettingsItem(icon = Icons.Default.Star, title = "Rate app")
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.padding(top = 18.dp, bottom = 6.dp),
        color = Color.Gray
    )
}

@Composable
fun SettingsItem(icon: Any, title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF5F3FF))
            .padding(14.dp)
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Icon
        if (icon is androidx.compose.ui.graphics.vector.ImageVector) {
            Icon(icon, contentDescription = null, tint = Color(0xFF6A4ACF))
        }

        Spacer(Modifier.width(12.dp))

        // Title
        Text(title, style = MaterialTheme.typography.bodyLarge)

        Spacer(Modifier.weight(1f))

        // Arrow
        Icon(Icons.Default.KeyboardArrowRight, contentDescription = null)
    }
}
