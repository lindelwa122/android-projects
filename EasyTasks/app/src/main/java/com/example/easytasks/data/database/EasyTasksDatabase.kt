package com.example.easytasks.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.easytasks.data.dao.ProjectDao
import com.example.easytasks.data.dao.TaskDao
import com.example.easytasks.data.dao.UserDao
import com.example.easytasks.data.models.Project
import com.example.easytasks.data.models.Task
import com.example.easytasks.data.models.User

/**
 * Database class with a singleton Instance object.
 */
@Database(
    entities = [User::class, Project::class, Task::class],
    version = 1,
    exportSchema = false
)
abstract class EasyTasksDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun taskDao(): TaskDao
    abstract fun projectDao(): ProjectDao

    companion object {
        @Volatile
        private var Instance: EasyTasksDatabase? = null

        fun getDatabase(context: Context): EasyTasksDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context = context,
                    klass = EasyTasksDatabase::class.java,
                    name = "easy_tasks_database"
                )
                    .fallbackToDestructiveMigration(false)
                    .build()
                    .also { Instance = it }
            }
        }
    }
}