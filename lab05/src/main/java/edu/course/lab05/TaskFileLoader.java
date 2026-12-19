
package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {

    private static final String EXPECTED_HEADER =
            "id;title;category;estimatedHours;status";

    public LoadResult load(Path path) {
        List<ProjectTask> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        List<String> lines;

        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException(
                    "Cannot read file: " + path, e);
        }

        if (lines.isEmpty() || !lines.get(0).equals(EXPECTED_HEADER)) {
            throw new DataLoadingException(
                    "Invalid file header",
                    new IllegalArgumentException("Invalid header"));
        }

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            int lineNumber = i + 1;

            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(";", -1);

            if (fields.length != 5) {
                errors.add(new ValidationError(
                        lineNumber,
                        "columns",
                        "Expected 5 columns"));
                continue;
            }

            String id = fields[0].trim();
            String title = fields[1].trim();
            String category = fields[2].trim();
            String hoursText = fields[3].trim();
            String statusText = fields[4].trim();

            String[] names = {
                    "id", "title", "category",
                    "estimatedHours", "status"
            };

            String[] values = {
                    id, title, category, hoursText, statusText
            };

            boolean hasEmptyField = false;

            for (int j = 0; j < values.length; j++) {
                if (values[j].isEmpty()) {
                    errors.add(new ValidationError(
                            lineNumber,
                            names[j],
                            "Field cannot be empty"));
                    hasEmptyField = true;
                }
            }

            if (hasEmptyField) {
                continue;
            }

            try {
                int estimatedHours = Integer.parseInt(hoursText);

                TaskStatus status = TaskStatus.valueOf(statusText);

                ProjectTask task = new ProjectTask(
                        id,
                        title,
                        category,
                        estimatedHours,
                        status
                );

                tasks.add(task);

            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        lineNumber,
                        "estimatedHours",
                        "Invalid number"));
            } catch (IllegalArgumentException e) {
                String field = "status";

                if (e.getMessage() != null
                        && e.getMessage().contains("Estimated hours")) {
                    field = "estimatedHours";
                }

                errors.add(new ValidationError(
                        lineNumber,
                        field,
                        e.getMessage() == null
                                ? "Invalid value"
                                : e.getMessage()));
            }
        }

        return new LoadResult(tasks, errors);
    }
}
