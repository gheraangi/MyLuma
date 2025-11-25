package id.antasari.myluma_230104040121.data

import kotlinx.coroutines.flow.Flow

class DiaryRepository(private val dao: DiaryDao) {
    fun entriesFlow(): Flow<List<DiaryEntry>> = dao.getAll()
    suspend fun insert(entry: DiaryEntry): Long = dao.insert(entry)
    suspend fun update(entry: DiaryEntry) = dao.update(entry)
    suspend fun delete(entry: DiaryEntry) = dao.delete(entry)
    suspend fun getById(id: Long): DiaryEntry? = dao.getById(id)
}
