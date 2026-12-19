
package edu.course.lab08;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TaskFileCounter {

    public static Integer countValidRecords(Path path) throws Exception {
        List<String> lines = Files.readAllLines(path);

        int count = 0;

        for (int i = 1; i < lines.size(); i++) {
            String[] fields = lines.get(i).split(";", -1);

            if (fields.length != 5) {
                continue;
            }

            boolean empty = false;

            for (String field : fields) {
                if (field.isBlank()) {
                    empty = true;
                    break;
                }
            }

            if (empty) {
                continue;
            }

            try {
                int hours = Integer.parseInt(fields[3].trim());

                if (hours <= 0) {
                    continue;
                }

                TaskStatus.valueOf(fields[4].trim());

                count++;

            } catch (IllegalArgumentException e) {
                // Некорректная запись пропускается
            }
        }

        return count;
    }
}
