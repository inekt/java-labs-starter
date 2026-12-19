
package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class IssueRegistry {

    private final Map<IssueId, ProjectTask> tasks;

    public IssueRegistry() {
        this.tasks = new HashMap<>();
    }

    // добавить или заменить задачу
    public void addOrUpdate(IssueId id, ProjectTask task) {
        Objects.requireNonNull(id, "issue ID нельзя null");
        Objects.requireNonNull(task, "задача нельзя null");

        tasks.put(id, task);
    }

    // получить задачу
    public ProjectTask get(IssueId id) {
        return tasks.get(id);
    }

    // удалить задачу
    public ProjectTask remove(IssueId id) {
        return tasks.remove(id);
    }

    // проверить наличие задачи
    public boolean contains(IssueId id) {
        return tasks.containsKey(id);
    }

    // получить количество задач
    public int size() {
        return tasks.size();
    }
}
