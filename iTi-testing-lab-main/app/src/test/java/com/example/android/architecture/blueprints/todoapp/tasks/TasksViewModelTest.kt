package com.example.android.architecture.blueprints.todoapp.tasks

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.getOrAwaitValue
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.not
import org.hamcrest.CoreMatchers.nullValue
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {

    @get:Rule
    val instantRule = InstantTaskExecutorRule()

    @Test
    fun addNewTask_setNewTaskEvent() {
        // Given Create ViewModel
        val application = ApplicationProvider.getApplicationContext<Application>()
        val tasksViewModel = TasksViewModel(application)

        // when addNewTask is called
        tasksViewModel.addNewTask()

        // then new task event is triggered
        val value = tasksViewModel.newTaskEvent.getOrAwaitValue()

        assertThat(value.getContentIfNotHandled(), not(nullValue()))
    }


    @Test
    fun setFiltering_completedTasks_setsCompletedLabel() {

        // Given Create ViewModel
        val application = ApplicationProvider.getApplicationContext<Application>()
        val tasksViewModel = TasksViewModel(application)

        // When add newFilter
        tasksViewModel.setFiltering(TasksFilterType.COMPLETED_TASKS)

        // Then
        val label = tasksViewModel.currentFilteringLabel.getOrAwaitValue()

        assertThat(
            label,
            `is`(com.example.android.architecture.blueprints.todoapp.R.string.label_completed)
        )
    }
}
