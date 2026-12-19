
package edu.course.lab04;

import java.util.Objects;

public final class ProjectTask {

    private final String title;
    private final String description;

    public ProjectTask(String title, String description) {
        this.title = Objects.requireNonNull(
                title, "название нельзя null"
        );

        this.description = Objects.requireNonNull(
                description, "описание нельзя null"
        );
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "ProjectTask{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
