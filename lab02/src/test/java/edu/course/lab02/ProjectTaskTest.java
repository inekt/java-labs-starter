package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProjectTaskTest {

    @Test
    void createsValidTask() {
        ProjectTask task = new ProjectTask("T-1", "Написать код", 10);
        
        assertEquals("T-1", task.getId());
        assertEquals("Написать код", task.getTitle());
        assertEquals(10, task.getEstimatedHours());
        assertEquals(TaskStatus.TODO, task.getStatus());
        assertFalse(task.isCompleted());
    }

    // --- проверки инвалиантов конструктор ---

    @Test
    void throwsExceptionOnNullId() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask(null, "Title", 5));
    }

    @Test
    void throwsExceptionOnEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("", "Title", 5));
    }

    @Test
    void throwsExceptionOnEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T-1", "   ", 5));
    }

    @Test
    void throwsExceptionOnNonPositiveHours() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T-1", "Title", 0));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("T-1", "Title", -5));
    }

    // --- проверки поведения методы ---

    @Test
    void changeStatusUpdatesStatus() {
        ProjectTask task = new ProjectTask("T-1", "Title", 5);
        
        task.changeStatus(TaskStatus.IN_PROGRESS);
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
        
        task.changeStatus(TaskStatus.DONE);
        assertEquals(TaskStatus.DONE, task.getStatus());
        assertTrue(task.isCompleted());
    }

    @Test
    void changeStatusThrowsOnNull() {
        ProjectTask task = new ProjectTask("T-1", "Title", 5);
        assertThrows(IllegalArgumentException.class, () -> task.changeStatus(null));
    }

    @Test
    void addHoursIncreasesEstimatedHours() {
        ProjectTask task = new ProjectTask("T-1", "Title", 5);
        
        task.addHours(3);
        assertEquals(8, task.getEstimatedHours());
    }

    @Test
    void addHoursThrowsOnNonPositiveValue() {
        ProjectTask task = new ProjectTask("T-1", "Title", 5);
        
        assertThrows(IllegalArgumentException.class, () -> task.addHours(0));
        assertThrows(IllegalArgumentException.class, () -> task.addHours(-2));
    }
}