package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PriorityTest {

    // --- тесты для EffortPriorityPolicy ---
    
    @Test
    void effortPolicyReturnsHoursAsPriority() {
        EffortPriorityPolicy policy = new EffortPriorityPolicy();
        ProjectTask task = new ProjectTask("T1", TaskStatus.TODO, 10);
        
        assertEquals(10, policy.calculatePriority(task));
    }

    @Test
    void prioritizerSelectsTaskWithMoreHoursUsingEffortPolicy() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        
        ProjectTask smallTask = new ProjectTask("T1", TaskStatus.TODO, 5);
        ProjectTask bigTask = new ProjectTask("T2", TaskStatus.TODO, 20);
        
        ProjectTask winner = prioritizer.selectMoreImportant(smallTask, bigTask);
        assertEquals("T2", winner.getId());
    }

    // --- тесты для StatusPriorityPolicy ---

    @Test
    void statusPolicyReturnsCorrectValues() {
        StatusPriorityPolicy policy = new StatusPriorityPolicy();
        
        assertEquals(2, policy.calculatePriority(new ProjectTask("1", TaskStatus.IN_PROGRESS, 5)));
        assertEquals(1, policy.calculatePriority(new ProjectTask("2", TaskStatus.TODO, 5)));
        assertEquals(0, policy.calculatePriority(new ProjectTask("3", TaskStatus.DONE, 5)));
    }

    @Test
    void prioritizerSelectsInProgressTaskUsingStatusPolicy() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy());
        
        ProjectTask todoTask = new ProjectTask("T1", TaskStatus.TODO, 100);
        ProjectTask inProgressTask = new ProjectTask("T2", TaskStatus.IN_PROGRESS, 1); // мало часов но в работе
        
        // у первой задачи больше часов вторая важнее по статусу
        ProjectTask winner = prioritizer.selectMoreImportant(todoTask, inProgressTask);
        assertEquals("T2", winner.getId());
    }
}