package id.antasari.p05.wargahub.data

import kotlinx.coroutines.flow.Flow

class LaporanRepository(
    private val laporanDao: LaporanDao
) {

    fun getAllLaporan(): Flow<List<LaporanEntity>> {
        return laporanDao.getAllLaporan()
    }

    suspend fun insertLaporan(laporan: LaporanEntity) {
        laporanDao.insertLaporan(laporan)
    }

    suspend fun updateLaporan(laporan: LaporanEntity) {
        laporanDao.updateLaporan(laporan)
    }

    suspend fun deleteLaporan(laporan: LaporanEntity) {
        laporanDao.deleteLaporan(laporan)
    }
}