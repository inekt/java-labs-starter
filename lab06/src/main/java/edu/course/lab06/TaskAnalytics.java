
package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TaskAnalytics {

    public static Map<TaskStatus, Integer> countByStatus(
            List<ProjectTask> tasks) {

        Map<TaskStatus, Integer> result =
                new EnumMap<>(TaskStatus.class);

        for (TaskStatus status : TaskStatus.values()) {
            result.put(status, 0);
        }

        for (ProjectTask task : tasks) {
            TaskStatus status = task.getStatus();
            result.put(status, result.get(status) + 1);
        }

        return result;
    }

    public static Set<String> getCategories(
            List<ProjectTask> tasks) {

        Set<String> result = new HashSet<>();

        for (ProjectTask task : tasks) {
            result.add(task.getCategory());
        }

        return result;
    }

    public static List<ProjectTask> sortByHours(
            List<ProjectTask> tasks) {

        List<ProjectTask> result = new ArrayList<>(tasks);

        result.sort(
                Comparator.comparingInt(ProjectTask::getEstimatedHours)
                        .thenComparing(ProjectTask::getId)
        );

        return result;
    }
}
