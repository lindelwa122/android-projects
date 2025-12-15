package com.example.storm.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.storm.data.dao.WeatherDao
import com.example.storm.data.models.Weather

@Database(
    entities = [Weather::class],
    version = 1,
    exportSchema = false
)
abstract class StormDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao

    companion object {
        @Volatile
        private var Instance: StormDatabase? = null

        fun getDatabase(context: Context): StormDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context = context,
                    klass = StormDatabase::class.java,
                    name = "storm_database"
                )
                    .fallbackToDestructiveMigration(false)
                    .build()
                    .also { Instance = it }
            }
        }
    }
}