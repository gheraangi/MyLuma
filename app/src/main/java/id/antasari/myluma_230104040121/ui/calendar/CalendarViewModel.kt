package id.antasari.myluma_230104040121.ui.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.antasari.myluma_230104040121.data.DiaryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class CalendarViewModel(private val repo: DiaryRepository) : ViewModel() {
    private val _byDate = MutableStateFlow<Map<LocalDate, List<id.antasari.myluma_230104040121.data.DiaryEntry>>>(emptyMap())
    val diaryByDate: StateFlow<Map<LocalDate, List<id.antasari.myluma_230104040121.data.DiaryEntry>>> = _byDate

    init {
        viewModelScope.launch {
            repo.entriesFlow().collect { list ->
                val map = list.groupBy { entry ->
                    Instant.ofEpochMilli(entry.timestamp).atZone(ZoneId.systemDefault()).toLocalDate()
                }.toSortedMap(compareByDescending { it })
                _byDate.value = map
            }
        }
    }
}
