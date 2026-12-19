package edu.course.lab03;

public class ProjectTask {
    private final String id;
    private final TaskStatus status;
    private final int estimatedHours;

    public ProjectTask(String id, TaskStatus status, int estimatedHours) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("пустой ID");
        if (status == null) throw new IllegalArgumentException("null статус");
        if (estimatedHours < 0) throw new IllegalArgumentException("часы не могут быть отрицательными");
        
        this.id = id;
        this.status = status;
        this.estimatedHours = estimatedHours;
    }

    public String getId() { return id; }
    public TaskStatus getStatus() { return status; }
    public int getEstimatedHours() { return estimatedHours; }
}