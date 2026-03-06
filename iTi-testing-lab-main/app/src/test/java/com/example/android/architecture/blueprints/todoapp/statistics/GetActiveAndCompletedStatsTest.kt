package com.example.android.architecture.blueprints.todoapp.statistics

import com.example.android.architecture.blueprints.todoapp.data.Task
import org.hamcrest.CoreMatchers.`is`
import org.junit.Assert.*
import org.junit.Test

class GetActiveAndCompletedStatsTest {

    @Test
    fun getActiveAndCompletedStats_noCompletedTasks_returnsHundredZero() {
        // given list of active tasks
        val list = listOf(
            Task(title = "task1", isCompleted = false),
            Task(title = "task2", isCompleted = false),
        )

        //when calling getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(list)

        // then return 100 active and zero completed
        assertThat(result.completedTasksPercent, `is`(0f))
        assertThat(result.activeTasksPercent, `is`(100f))

        // assertEquals(0f, result.completedTasksPercent)
        // assertEquals(100f, result.activeTasksPercent)
    }

    @Test
    fun getActiveAndCompletedStats_twoCompletedThreeActive_returnsSixtyForty() {

        // given list of two completed task and three active task
        val list = listOf(
            Task(title = "task1", isCompleted = true),
            Task(title = "task1", isCompleted = true),
            Task(title = "task2", isCompleted = false),
            Task(title = "task2", isCompleted = false),
            Task(title = "task2", isCompleted = false),
        )

        //when calling getActiveAndCompletedStats

        val result = getActiveAndCompletedStats(list)


        // then return 60 active and 40 completed
        assertThat(result.completedTasksPercent, `is`(40f))
        assertThat(result.activeTasksPercent, `is`(60f))

    }

    @Test
    fun getActiveAndCompletedStats_emptyTasksList_returnsZeroZero() {

        // given empty list
        val list = emptyList<Task>()

        // when calling getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(list)

        // then return 0 active and 0 completed
        assertThat(result.completedTasksPercent, `is`(0f))
        assertThat(result.activeTasksPercent, `is`(0f))
    }

    @Test
    fun getActiveAndCompletedStats_nullTasksList_returnsZeroZero() {
        // given null list
        val list: List<Task>? = null

        // when calling getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(list)

        // then return 0 active and 0 completed
        assertThat(result.completedTasksPercent, `is`(0f))
        assertThat(result.activeTasksPercent, `is`(0f))
    }

}