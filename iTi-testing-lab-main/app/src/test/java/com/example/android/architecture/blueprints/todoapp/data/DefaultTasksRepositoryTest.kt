package com.example.android.architecture.blueprints.todoapp.data.source

import com.example.android.architecture.blueprints.todoapp.data.Result.Success
import com.example.android.architecture.blueprints.todoapp.data.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Before
import org.junit.Test

class DefaultTasksRepositoryTest {

    private lateinit var repository: DefaultTasksRepository
    private lateinit var fakeRemoteDatasource: FakeDatasource
    private lateinit var fakeLocalDatasource: FakeDatasource

    private val localTasksList = listOf(
        Task(title = "task1", isCompleted = true),
        Task(title = "task1", isCompleted = true),
        Task(title = "task2", isCompleted = false),
        Task(title = "task2", isCompleted = false),
        Task(title = "task2", isCompleted = false),
    )
    private val remoteTasksList = listOf(
        Task(title = "task1", isCompleted = true),
        Task(title = "task1", isCompleted = true),
        Task(title = "task2", isCompleted = false),
        Task(title = "task2", isCompleted = false),
        Task(title = "task2", isCompleted = false),
    )

    @Before
    fun setup() {
        fakeLocalDatasource = FakeDatasource(localTasksList.toMutableList())
        fakeRemoteDatasource = FakeDatasource(remoteTasksList.toMutableList())

        repository = DefaultTasksRepository(
            fakeRemoteDatasource,
            fakeLocalDatasource,
            ioDispatcher = Dispatchers.Unconfined
        )
    }

    @Test
    fun getTasks_forceUpdateTrue_returnListFromRemote() = runTest {
        // When get allTasks force update is true
        val result = repository.getTasks(true) as Success

        // Then the tasks should come from remote data
        assertThat(result.data, `is`(remoteTasksList))
    }

    @Test
    fun getTasks_forceUpdateFalse_returnListFromLocal() = runTest {
        // When get allTasks force update is false
        val result = repository.getTasks(false) as Success

        // Then the tasks should come from local data
        assertThat(result.data, `is`(localTasksList))
    }
}
