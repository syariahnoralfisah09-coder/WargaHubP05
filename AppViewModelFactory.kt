package id.antasari.p05.wargahub.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import id.antasari.p05.wargahub.data.LaporanRepository

class AppViewModelFactory(
    private val repository: LaporanRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }

        if (modelClass.isAssignableFrom(FormViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FormViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}