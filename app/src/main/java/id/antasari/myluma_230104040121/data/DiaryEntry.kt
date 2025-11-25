package id.antasari.myluma_230104040121.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diary_entries")
data class DiaryEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val content: String,
    val mood: String = "Calm", // simple mood label: Happy, Calm, Sad, Angry, Tired, Cool
    val timestamp: Long = System.currentTimeMillis()
)
