
package edu.course.lab08;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    @TempDir
    Path tempDir;

    private final BatchProcessor<Integer, Integer> processor =
            new BatchProcessor<>();

    @Test
    void processesTasksSequentially() {
        List<TaskResult<Integer>> result =
                processor.processSequentially(
                        List.of(1, 2, 3),
                        number -> number * 2
                );

        assertEquals(3, result.size());
        assertEquals(2, result.get(0).value());
        assertEquals(4, result.get(1).value());
        assertEquals(6, result.get(2).value());
    }

    @Test
    void handlesEmptyList() {
        List<TaskResult<Integer>> result =
                processor.processSequentially(
                        List.of(), number -> number * 2
                );

        assertTrue(result.isEmpty());
    }

    @Test
    void handlesTaskError() {
        List<TaskResult<Integer>> result =
                processor.processSequentially(
                        List.of(1, 0, 2),
                        number -> 10 / number
                );

        assertTrue(result.get(0).isSuccess());
        assertFalse(result.get(1).isSuccess());
        assertTrue(result.get(2).isSuccess());
    }

    @Test
    void processesTasksConcurrently() throws InterruptedException {
        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> result =
                    processor.processConcurrently(
                            List.of(1, 2, 3),
                            number -> number * 2,
                            executor
                    );

            assertEquals(3, result.size());
            assertEquals(2, result.get(0).value());
            assertEquals(4, result.get(1).value());
            assertEquals(6, result.get(2).value());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void preservesOrderWhenTasksFinishInDifferentOrder()
            throws InterruptedException {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        CountDownLatch secondFinished = new CountDownLatch(1);

        try {
            List<TaskResult<Integer>> result =
                    processor.processConcurrently(
                            List.of(1, 2),
                            number -> {
                                if (number == 1) {
                                    secondFinished.await();
                                    return 10;
                                }

                                secondFinished.countDown();
                                return 20;
                            },
                            executor
                    );

            assertEquals(10, result.get(0).value());
            assertEquals(20, result.get(1).value());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void concurrentProcessingKeepsErrors()
            throws InterruptedException {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> result =
                    processor.processConcurrently(
                            List.of(1, 0, 2),
                            number -> 10 / number,
                            executor
                    );

            assertTrue(result.get(0).isSuccess());
            assertFalse(result.get(1).isSuccess());
            assertTrue(result.get(2).isSuccess());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void doesNotChangeInputList() {
        List<Integer> inputs = List.of(1, 2, 3);

        processor.processSequentially(inputs, number -> number * 2);

        assertEquals(List.of(1, 2, 3), inputs);
    }

    @Test
    void preparationExecutorTest() throws Exception {
        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        try {
            List<Future<Integer>> futures = List.of(
                    executor.submit(() -> 10),
                    executor.submit(() -> 20),
                    executor.submit(() -> 30)
            );

            List<Integer> result = List.of(
                    futures.get(0).get(),
                    futures.get(1).get(),
                    futures.get(2).get()
            );

            assertEquals(List.of(10, 20, 30), result);

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void countsValidRecordsInFile() throws Exception {
        Path file = tempDir.resolve("tasks.txt");

        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-1;Testing;backend;5;TODO",
                "T-2;Design;frontend;abc;DONE",
                "T-3;Development;backend;3;IN_PROGRESS"
        ));

        Integer result = TaskFileCounter.countValidRecords(file);

        assertEquals(2, result);
    }

    @Test
    void processesSeveralFiles() throws InterruptedException {
        Path file1 = tempDir.resolve("file1.txt");
        Path file2 = tempDir.resolve("file2.txt");

        try {
            Files.write(file1, List.of(
                    "id;title;category;estimatedHours;status",
                    "T-1;Testing;backend;5;TODO"
            ));

            Files.write(file2, List.of(
                    "id;title;category;estimatedHours;status",
                    "T-2;Design;frontend;3;DONE",
                    "T-3;Code;backend;4;TODO"
            ));

        } catch (Exception e) {
            fail(e);
        }

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            BatchProcessor<Path, Integer> fileProcessor =
                    new BatchProcessor<>();

            List<TaskResult<Integer>> result =
                    fileProcessor.processConcurrently(
                            List.of(file1, file2),
                            TaskFileCounter::countValidRecords,
                            executor
                    );

            assertEquals(1, result.get(0).value());
            assertEquals(2, result.get(1).value());

        } finally {
            executor.shutdown();
        }
    }

}
