
package edu.course.lab07;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    // фильтрация задач по статусу
    public static List<ProjectTask> filterByStatus(
            List<ProjectTask> tasks, TaskStatus status) {

        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .toList();
    }

    // получение отсортированных категорий
    public static List<String> getCategories(
            List<ProjectTask> tasks) {

        return tasks.stream()
                .map(task -> task.getCategory().trim().toLowerCase())
                .distinct()
                .sorted()
                .toList();
    }

    // подсчёт задач по категориям
    public static Map<String, Long> countByCategory(
            List<ProjectTask> tasks) {

        return tasks.stream()
                .collect(Collectors.groupingBy(
                        task -> task.getCategory().trim().toLowerCase(),
                        Collectors.counting()
                ));
    }

    // поиск задачи с максимальной трудоёмкостью
    public static Optional<ProjectTask> findMostDifficult(
            List<ProjectTask> tasks) {

        return tasks.stream()
                .max((task1, task2) ->
                        Integer.compare(
                                task1.getEstimatedHours(),
                                task2.getEstimatedHours()
                        ));
    }

    // сортировка по трудоёмкости и названию
    public static List<ProjectTask> sortTasks(
            List<ProjectTask> tasks) {

        return tasks.stream()
                .sorted((task1, task2) -> {
                    int result = Integer.compare(
                            task1.getEstimatedHours(),
                            task2.getEstimatedHours()
                    );

                    if (result == 0) {
                        result = task1.getTitle().compareTo(task2.getTitle());
                    }

                    return result;
                })
                .toList();
    }
}
