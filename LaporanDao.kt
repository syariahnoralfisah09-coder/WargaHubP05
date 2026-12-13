package id.antasari.p05.wargahub.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LaporanDao {

    @Query("SELECT * FROM laporan ORDER BY id DESC")
    fun getAllLaporan(): Flow<List<LaporanEntity>>

    @Insert
    suspend fun insertLaporan(laporan: LaporanEntity)

    @Update
    suspend fun updateLaporan(laporan: LaporanEntity)

    @Delete
    suspend fun deleteLaporan(laporan: LaporanEntity)
}