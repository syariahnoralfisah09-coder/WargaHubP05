package id.antasari.p05.wargahub.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.antasari.p05.wargahub.data.LaporanEntity
import id.antasari.p05.wargahub.data.LaporanRepository
import kotlinx.coroutines.launch

class FormViewModel(
    private val repository: LaporanRepository
) : ViewModel() {

    fun simpanLaporan(
        judul: String,
        kategori: String,
        deskripsi: String,
        selesai: () -> Unit
    ) {
        viewModelScope.launch {
            repository.insertLaporan(
                LaporanEntity(
                    judul = judul,
                    kategori = kategori,
                    deskripsi = deskripsi
                )
            )
            selesai()
        }
    }

    fun ubahLaporan(laporan: LaporanEntity, selesai: () -> Unit) {
        viewModelScope.launch {
            repository.updateLaporan(laporan)
            selesai()
        }
    }
}