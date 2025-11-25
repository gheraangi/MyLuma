package id.antasari.myluma_230104040121.ui.components

import java.text.SimpleDateFormat
import java.util.*

object DateFormatter {
    private val fmt = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale("id"))
    fun format(timestamp: Long): String = fmt.format(Date(timestamp))
    fun dayLabel(timestamp: Long): String {
        val fmt2 = SimpleDateFormat("dd MMM yyyy", Locale("id"))
        return fmt2.format(Date(timestamp))
    }
    fun dayNumber(ts: Long) =
        SimpleDateFormat("dd", Locale.getDefault()).format(Date(ts))

    fun monthName(ts: Long) =
        SimpleDateFormat("MMM", Locale.getDefault()).format(Date(ts))

}
