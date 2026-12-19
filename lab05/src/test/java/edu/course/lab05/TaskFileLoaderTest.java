
package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskFileLoaderTest {

    @TempDir
    Path tempDir;

    private final TaskFileLoader loader = new TaskFileLoader();

    private Path createFile(String... lines) throws IOException {
        Path file = tempDir.resolve("tasks.txt");
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return file;
    }

    private String header() {
        return "id;title;category;estimatedHours;status";
    }

    @Test
    void loadsCorrectFile() throws IOException {
        Path file = createFile(
                header(),
                "T-101;Prepare release;backend;8;TODO"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getTasks().size());
        assertEquals(0, result.getErrors().size());
        assertEquals("T-101", result.getTasks().get(0).getId());
    }

    @Test
    void loadsUnicodeText() throws IOException {
        Path file = createFile(
                header(),
                "T-102;Разработка приложения;backend;5;IN_PROGRESS"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getTasks().size());
        assertEquals(
                "Разработка приложения",
                result.getTasks().get(0).getTitle()
        );
    }

    @Test
    void detectsEmptyField() throws IOException {
        Path file = createFile(
                header(),
                "T-103;;backend;5;TODO"
        );

        LoadResult result = loader.load(file);

        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("title", result.getErrors().get(0).getField());
    }

    @Test
    void detectsInvalidNumber() throws IOException {
        Path file = createFile(
                header(),
                "T-104;Testing;backend;abc;TODO"
        );

        LoadResult result = loader.load(file);

        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals(
                "estimatedHours",
                result.getErrors().get(0).getField()
        );
    }

    @Test
    void detectsUnknownStatus() throws IOException {
        Path file = createFile(
                header(),
                "T-105;Testing;backend;5;UNKNOWN"
        );

        LoadResult result = loader.load(file);

        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void detectsIncorrectColumnCount() throws IOException {
        Path file = createFile(
                header(),
                "T-106;Testing;backend;5"
        );

        LoadResult result = loader.load(file);

        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("columns", result.getErrors().get(0).getField());
    }

    @Test
    void loadsValidRowsAndCollectsErrors() throws IOException {
        Path file = createFile(
                header(),
                "T-107;First task;backend;5;TODO",
                "T-108;Second task;frontend;abc;DONE",
                "T-109;Third task;testing;3;IN_PROGRESS"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void throwsExceptionWhenFileDoesNotExist() {
        Path file = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );

        assertNotNull(exception.getCause());
    }
}
