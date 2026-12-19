
package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private List<ProjectTask> createTasks() {
        return List.of(
                new ProjectTask("T-1", "Testing", "Backend",
                        8, TaskStatus.DONE),

                new ProjectTask("T-2", "Development", "Frontend",
                        3, TaskStatus.TODO),

                new ProjectTask("T-3", "Analysis", "Backend",
                        5, TaskStatus.IN_PROGRESS),

                new ProjectTask("T-4", "Design", "Design",
                        3, TaskStatus.TODO)
        );
    }

    @Test
    void filtersTasksByStatus() {
        List<ProjectTask> result =
                DataAnalytics.filterByStatus(
                        createTasks(), TaskStatus.TODO);

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(
                task -> task.getStatus() == TaskStatus.TODO));
    }

    @Test
    void returnsEmptyListWhenNoTasksMatch() {
        List<ProjectTask> result =
                DataAnalytics.filterByStatus(
                        List.of(), TaskStatus.DONE);

        assertTrue(result.isEmpty());
    }

    @Test
    void returnsSortedCategories() {
        List<String> result =
                DataAnalytics.getCategories(createTasks());

        assertEquals(
                List.of("backend", "design", "frontend"),
                result
        );
    }

    @Test
    void countsTasksByCategory() {
        Map<String, Long> result =
                DataAnalytics.countByCategory(createTasks());

        assertEquals(2L, result.get("backend"));
        assertEquals(1L, result.get("frontend"));
        assertEquals(1L, result.get("design"));
    }

    @Test
    void findsTaskWithMaximumHours() {
        Optional<ProjectTask> result =
                DataAnalytics.findMostDifficult(createTasks());

        assertTrue(result.isPresent());
        assertEquals("T-1", result.get().getId());
    }

    @Test
    void returnsEmptyOptionalForEmptyList() {
        Optional<ProjectTask> result =
                DataAnalytics.findMostDifficult(List.of());

        assertTrue(result.isEmpty());
    }

    @Test
    void sortsTasksByHoursAndTitle() {
        List<ProjectTask> result =
                DataAnalytics.sortTasks(createTasks());

        assertEquals("Design", result.get(0).getTitle());
        assertEquals("Development", result.get(1).getTitle());
        assertEquals("Analysis", result.get(2).getTitle());
        assertEquals("Testing", result.get(3).getTitle());
    }

    @Test
    void doesNotChangeOriginalList() {
        List<ProjectTask> tasks = createTasks();

        List<String> originalIds = tasks.stream()
                .map(ProjectTask::getId)
                .toList();

        DataAnalytics.sortTasks(tasks);

        List<String> currentIds = tasks.stream()
                .map(ProjectTask::getId)
                .toList();

        assertEquals(originalIds, currentIds);
    }
    @Test
    void preparationStreamTest() {
        List<String> words = new java.util.ArrayList<>(
                List.of("java", "", "git", "maven", "api")
        );

        List<String> original = new java.util.ArrayList<>(words);

        List<String> result = words.stream()
                .filter(word -> !word.isEmpty())
                .map(String::toUpperCase)
                .sorted((a, b) -> {
                    int comparison = Integer.compare(a.length(), b.length());

                    if (comparison == 0) {
                        return a.compareTo(b);
                    }

                    return comparison;
                })
                .toList();

        assertEquals(
                List.of("API", "GIT", "JAVA", "MAVEN"),
                result
        );

        assertEquals(original, words);
    }
}
