package id.antasari.p05.wargahub.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase

@Database(
    entities = [LaporanEntity::class],
    version = 1,
    exportSchema = true
)
abstract class WargaHubDatabase : RoomDatabase() {

    abstract fun laporanDao(): LaporanDao

    companion object {
        @Volatile
        private var INSTANCE: WargaHubDatabase? = null

        fun getDatabase(context: Context): WargaHubDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    WargaHubDatabase::class.java,
                    "wargahub_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}