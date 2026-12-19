package edu.course.lab03;

public class TaskPrioritizer {
    private final PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        this.policy = policy;
    }

    // возвращает ту задачу у которой приоритет выше
    public ProjectTask selectMoreImportant(ProjectTask task1, ProjectTask task2) {
        if (policy.calculatePriority(task1) >= policy.calculatePriority(task2)) {
            return task1;
        }
        return task2;
    }
}