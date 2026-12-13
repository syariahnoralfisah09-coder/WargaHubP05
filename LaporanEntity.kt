package id.antasari.p05.wargahub.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "laporan")
data class LaporanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val kategori: String,
    val deskripsi: String,
    val tanggal: Long = System.currentTimeMillis()
)