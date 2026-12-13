package id.antasari.p05.wargahub

import android.app.Application
import id.antasari.p05.wargahub.data.WargaHubDatabase
import id.antasari.p05.wargahub.data.LaporanRepository

class WargaHubApp : Application() {

    val database by lazy {
        WargaHubDatabase.getDatabase(this)
    }

    val repository by lazy {
        LaporanRepository(database.laporanDao())
    }
}