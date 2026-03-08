package com.example.android.architecture.blueprints.todo.source.local

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.android.architecture.blueprints.todoapp.data.Result
import com.example.android.architecture.blueprints.todoapp.data.Task
import com.example.android.architecture.blueprints.todoapp.data.source.local.TasksDao
import com.example.android.architecture.blueprints.todoapp.data.source.local.TasksLocalDataSource
import com.example.android.architecture.blueprints.todoapp.data.source.local.ToDoDatabase
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TasksLocalDataSourceTest {

    private lateinit var tasksDao: TasksDao
    private lateinit var db: ToDoDatabase
    private lateinit var localDataSource: TasksLocalDataSource

    @get:Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    @Before
    fun setup() {
        val application = ApplicationProvider.getApplicationContext<Application>()
        db = Room.inMemoryDatabaseBuilder(
            context = application,
            klass = ToDoDatabase::class.java
        ).build()

        tasksDao = db.taskDao()
        localDataSource = TasksLocalDataSource(tasksDao)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun saveTask_getTask() = runTest {

        // Given a task saved in the local data source
        val task = Task(id = "1", title = "title", description = "description")
        // when saving a task in the local data source
        localDataSource.saveTask(task)
        // then task can be retrieved by id from the local data source
        val expectedTask = localDataSource.getTask(taskId = "1") as Result.Success
        assertThat(expectedTask.data, `is`( task))
    }
}