package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        return switch (task.getStatus()) {
            case IN_PROGRESS -> 2;
            case TODO -> 1;
            case DONE -> 0;
        };
    }
}