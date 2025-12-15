package com.example.easytasks.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.easytasks.data.models.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(task: Task)

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)

    @Query("SELECT * FROM task GROUP BY priority ORDER BY priority")
    fun getAllTasks(): Flow<List<Task>>

    @Query(
        "SELECT * FROM task " +
                "WHERE projectId = :projectId " +
                "GROUP BY priority ORDER BY priority"
    )
    fun getAllTasksInProject(projectId: Int): Flow<List<Task>>

    @Query("SELECT * FROM task WHERE id = :id")
    fun getTask(id: Int): Flow<Task>
}