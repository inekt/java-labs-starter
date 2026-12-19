
package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TaskAnalyticsTest {

    private List<ProjectTask> createTasks() {
        return List.of(
                new ProjectTask("T-3", "backend", 8, TaskStatus.DONE),
                new ProjectTask("T-1", "frontend", 3, TaskStatus.TODO),
                new ProjectTask("T-2", "backend", 3, TaskStatus.IN_PROGRESS)
        );
    }

    @Test
    void countsTasksByStatus() {
        Map<TaskStatus, Integer> result =
                TaskAnalytics.countByStatus(createTasks());

        assertEquals(1, result.get(TaskStatus.TODO));
        assertEquals(1, result.get(TaskStatus.IN_PROGRESS));
        assertEquals(1, result.get(TaskStatus.DONE));
    }

    @Test
    void returnsUniqueCategories() {
        Set<String> result =
                TaskAnalytics.getCategories(createTasks());

        assertEquals(Set.of("backend", "frontend"), result);
    }

    @Test
    void sortsTasksByHoursAndId() {
        List<ProjectTask> tasks = createTasks();

        List<ProjectTask> result =
                TaskAnalytics.sortByHours(tasks);

        assertEquals("T-1", result.get(0).getId());
        assertEquals("T-2", result.get(1).getId());
        assertEquals("T-3", result.get(2).getId());
    }

    @Test
    void doesNotChangeOriginalList() {
        List<ProjectTask> tasks = createTasks();

        TaskAnalytics.sortByHours(tasks);

        assertEquals("T-3", tasks.get(0).getId());
    }
}
