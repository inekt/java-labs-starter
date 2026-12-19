
package edu.course.lab05;

public class ProjectTask {
    private final String id;
    private final String title;
    private final String category;
    private TaskStatus status;
    private final int estimatedHours;

    public ProjectTask(String id, String title, String category,
                       int estimatedHours, TaskStatus status) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }

        if (estimatedHours <= 0) {
            throw new IllegalArgumentException(
                    "Estimated hours must be positive");
        }

        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        this.id = id;
        this.title = title;
        this.category = category;
        this.estimatedHours = estimatedHours;
        this.status = status;
    }

    public void changeStatus(TaskStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        this.status = newStatus;
    }

    public boolean isCompleted() {
        return status == TaskStatus.DONE;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }
}
