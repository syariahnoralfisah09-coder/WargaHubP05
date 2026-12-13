package id.antasari.p05.wargahub.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.antasari.p05.wargahub.data.LaporanEntity
import id.antasari.p05.wargahub.data.LaporanRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: LaporanRepository
) : ViewModel() {

    val semuaLaporan = repository.getAllLaporan()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun hapusLaporan(laporan: LaporanEntity) {
        viewModelScope.launch {
            repository.deleteLaporan(laporan)
        }
    }
}