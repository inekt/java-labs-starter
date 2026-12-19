package edu.course.lab02;

public class ProjectTask {
    private final String id;
    private final String title;
    private TaskStatus status;
    private int estimatedHours;

    public ProjectTask(String id, String title, int estimatedHours) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("не может быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("^тоже^");
        }
        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("oценка должна быть положительной");
        }

        this.id = id;
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.status = TaskStatus.TODO; // новая задача в статусе TODO
    }

    // меняется ТОЛЬКО через этот метод сеттера нет
    public void changeStatus(TaskStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Статус не может быть null");
        }
        this.status = newStatus;
    }

    public boolean isCompleted() {
        return this.status == TaskStatus.DONE;
    }

    // yв трудоемкости на положительное число
    public void addHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("часы должны быть положительными");
        }
        this.estimatedHours += hours;
    }

    // tолько гетеры
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }
}
