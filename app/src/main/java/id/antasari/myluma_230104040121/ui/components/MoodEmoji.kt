package id.antasari.myluma_230104040121.ui.components

fun moodEmoji(mood: String): String {
    return when (mood.lowercase()) {
        "happy" -> "😊"
        "sad" -> "😢"
        "angry" -> "😡"
        "love" -> "😍"
        "tired" -> "🥱"
        "stress" -> "😣"
        "excited" -> "🤩"
        else -> "🙂"
    }
}
