package com.example.android.architecture.blueprints.todo.source.local

import android.app.Application
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.android.architecture.blueprints.todoapp.data.Task
import com.example.android.architecture.blueprints.todoapp.data.source.local.TasksDao
import com.example.android.architecture.blueprints.todoapp.data.source.local.ToDoDatabase
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.After
import org.junit.Before
import org.junit.Test

class TasksDAOTest {

    private lateinit var tasksDao: TasksDao
    private lateinit var db: ToDoDatabase

    @Before
    fun setup() {
        val application = ApplicationProvider.getApplicationContext<Application>()
        db = Room.inMemoryDatabaseBuilder(
            context = application,
            klass = ToDoDatabase::class.java
        ).build()

        tasksDao = db.taskDao()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun insertTask_getTaskById() = runTest {
        // Given a task inserted in the database
        val task = Task(id = "1", title = "title", description = "description")

        // when inserting a task in the database
        tasksDao.insertTask(task)

        // then task can be retrieved by id from the database
        val expectedTask = tasksDao.getTaskById(taskId = "1")
        assertThat( expectedTask!!.id,  `is`(task.id))
        assertThat(expectedTask, `is`( task))
    }

}